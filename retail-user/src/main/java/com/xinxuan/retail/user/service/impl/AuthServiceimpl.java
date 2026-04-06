package com.xinxuan.retail.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xinxuan.retail.common.exception.BusinessException;
import com.xinxuan.retail.common.result.ResultCode;
import com.xinxuan.retail.common.util.JwtUtil;
import com.xinxuan.retail.user.dto.LoginRequest;
import com.xinxuan.retail.user.dto.LoginResponse;
import com.xinxuan.retail.user.dto.PasswordChangeRequest;
import com.xinxuan.retail.user.entity.SysUser;
import com.xinxuan.retail.user.mapper.SysUserMapper;
import com.xinxuan.retail.user.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final SysUserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    private final RedisTemplate<String,Object> redisTemplate;


    @PostConstruct
    public void init() {
        log.info("初始化用户密码...");
        List<Long> userIds = Arrays.asList(1L, 2L, 3L, 4L, 5L, 6L);
        for (Long userId : userIds) {
            SysUser user = userMapper.selectById(userId);
            if (user != null) {
                String encoded = passwordEncoder.encode("123456");
                user.setPassword(encoded);
                userMapper.updateById(user);
                log.info("用户 {} 密码已更新：{}", user.getUsername(), encoded);
            }
        }
        log.info("用户密码初始化完成！");
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        //LambdaQueryWrapper构造查询条件
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, request.getUsername());
        //查询用户
        SysUser sysUser = userMapper.selectOne(wrapper);
        //验证用户是否存在
        if (sysUser == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "Invalid username or password");
        }
        //验证密码（注意密码加密了，因此一定是通过matches方法，通过BCrypt进行比对）
        if (!passwordEncoder.matches(request.getPassword(), sysUser.getPassword())) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "Invalid username or password");
        }
        //判断账号是否被禁用
        if (sysUser.getStatus() == 0) {
            throw new BusinessException(ResultCode.FORBIDDEN.getCode(), "Account is disabled");
        }


        //验证通过，则生成JWT token
        String token = jwtUtil.generateToken(sysUser.getId(), sysUser.getUsername());

        //组装并返回登录结果
        return LoginResponse.builder()
                .userId(sysUser.getId())
                .username(sysUser.getUsername())
                .realName(sysUser.getRealName())
                .token(token)
                .build();
    }

    @Override
    public void changePassword(Long userId, PasswordChangeRequest request) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "User not found");
        }
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "Old password is incorrect");
        }
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userMapper.updateById(user);
    }


    @Override
    public String refreshToken(String token) {
        if (!StringUtils.hasText(token)) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "Token cannot be empty");
        }
        if (!jwtUtil.validateToken(token)) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "Token is invalid or expired");
        }
        Long userId = jwtUtil.getUserId(token);
        String username = jwtUtil.getUsername(token);
        return jwtUtil.generateToken(userId, username);
    }



    @Override
    public void logout(String token) {

        //1.获取Token剩余有效时间
        long remainMillis = jwtUtil.getExpiration(token);

        // 转换为秒
        long remainSeconds = remainMillis / 1000;

        if(remainSeconds > 0){
            redisTemplate.opsForValue().set(
                    "blacklist:"+ token,
                    "1",
                    remainSeconds,
                    TimeUnit.SECONDS
            );

        }
    }

    public void registerNewUser(){

        //TODO:管理用户注册？？

    }
}