package com.xinxuan.retail.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xinxuan.retail.common.exception.BusinessException;
import com.xinxuan.retail.common.result.Result;
import com.xinxuan.retail.common.result.ResultCode;
import com.xinxuan.retail.common.util.JwtUtil;
import com.xinxuan.retail.user.dto.LoginRequest;
import com.xinxuan.retail.user.dto.LoginResponse;
import com.xinxuan.retail.user.dto.PasswordChangeRequest;
import com.xinxuan.retail.user.dto.RefreshTokenRequest;
import com.xinxuan.retail.user.entity.SysPermission;
import com.xinxuan.retail.user.entity.SysRolePermission;
import com.xinxuan.retail.user.service.SysPermissionService;
import com.xinxuan.retail.user.service.SysRolePermissionService;
import com.xinxuan.retail.user.service.SysRoleService;
import com.xinxuan.retail.user.service.SysUserRoleService;
import com.xinxuan.retail.user.service.AuthService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.el.parser.Token;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 认证管理 Controller
 */
@Api(tags = "认证管理")
@RestController
@RequestMapping("/user/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @Autowired
    SysUserRoleService sysUserRoleService;

    @Autowired
    SysRoleService sysRoleService;

    @Autowired
    SysRolePermissionService sysRolePermissionService;

    @Autowired
    SysPermissionService sysPermissionService;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    private RedisTemplate<String,Object> redisTemplate;

    /**
     * 用户登录
     * AuthController、AuthServiceImpl---login
     * LoginRequest DTO
     */
    @ApiOperation("用户登录") //Knife4j中文档显示的名称
    @PostMapping("/login")
    public Result<LoginResponse> login(
            @ApiParam("登录信息") //
            @RequestBody  //从请求体中获取数据
            @Validated   //触发LoginRequest DTO中的@NotBlank注解 触发JSR-303校验
            LoginRequest request) {
        return Result.success(authService.login(request));
    }

    //---Login流程---
    //客户端发起请求
    //POST /user/auth/login
    //@RequestBody -- 从请求体拿到username/password -- LoginRequest封装
    //@Validated --参数校验
    //调用authServiceImpl.login()




    /**
     * 用户退出
     */
    @ApiOperation("用户退出")
    @PostMapping("/logout")
    public Result<?> logout(
            @ApiParam("用户退出")

            @RequestHeader("Authorization") String authorization

    ) {
        //去掉“Bearer前缀 ，得到纯Token
        String token = authorization.substring(7).trim();
        authService.logout(token);
        return Result.success("退出成功");
    }

    /**
     * 刷新 token
     */
    @ApiOperation(value = "刷新 Token", notes = "请求体传入 token 字段（兼容纯字符串请求体），返回新的 token")
    @PostMapping("/refresh")
    public Result<String> refresh(
            @ApiParam(value = "刷新 token 请求体", required = true) @RequestBody @Validated RefreshTokenRequest request) {
        String token = request.extractToken();
        String newToken = authService.refreshToken(token);
        return Result.success(newToken);
    }

    /**
     * 修改密码
     */
    @ApiOperation(value = "修改密码", notes = "需要在请求头携带 Authorization: Bearer <token>")
    @PutMapping("/password")
    public Result<?> changePassword(
            @ApiParam("密码信息") @RequestBody @Validated PasswordChangeRequest request,
            @ApiParam(value = "Bearer Token", required = true, example = "Bearer eyJhbGciOiJIUzI1NiJ9...") @RequestHeader("Authorization") String authorization) {
        Long userId = extractUserIdFromAuthorization(authorization);
        //userID从Token从提取出来
        authService.changePassword(userId, request);
        return Result.success("密码修改成功");
    }

    //
    private Long extractUserIdFromAuthorization(String authorization) {


        if (!StringUtils.hasText(authorization) || !authorization.startsWith("Bearer ")) {
            throw new BusinessException(ResultCode.UNAUTHORIZED.getCode(), "无效的 Authorization 头");
        }
        //这里拿到Token
        String token = authorization.substring(7).trim();


        //LogOut验证逻辑 检查黑名单该Token是否存在
        Boolean isBlackList = redisTemplate.hasKey("blacklist:" + token);
        if(Boolean.TRUE.equals(isBlackList)){
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(),"Token已失效，请重新登录");
        }

        if (!StringUtils.hasText(token) || !jwtUtil.validateToken(token)) {
            throw new BusinessException(ResultCode.UNAUTHORIZED.getCode(), "token 无效或已过期");
        }
        return jwtUtil.getUserId(token);
    }
    /**
     * 查询用户权限列表
     */
    @ApiOperation(value = "查询用户权限列表", notes = "读取当前登录用户权限，需要 Authorization: Bearer <token>")
    @GetMapping("/permissions")
    public Result<List<SysPermission>> getUserPermissions(
            @ApiParam(value = "Bearer Token", required = true, example = "Bearer eyJhbGciOiJIUzI1NiJ9...") @RequestHeader("Authorization") String authorization) {
        Long userId = extractUserIdFromAuthorization(authorization);
        // 1. 查询用户的所有角色 ID
        List<Long> roleIds = sysUserRoleService.getRoleIdsByUserId(userId);
        if (roleIds == null || roleIds.isEmpty()) {
            return Result.success(java.util.Collections.emptyList());
        }

        // 2. 查询这些角色的所有权限 ID
        LambdaQueryWrapper<SysRolePermission> rpWrapper = new LambdaQueryWrapper<>();
        rpWrapper.in(SysRolePermission::getRoleId, roleIds);
        List<SysRolePermission> rolePermissions = sysRolePermissionService.list(rpWrapper);

        List<Long> permissionIds = rolePermissions.stream()
                .map(SysRolePermission::getPermissionId)
                .distinct()
                .collect(Collectors.toList());

        if (permissionIds == null || permissionIds.isEmpty()) {
            return Result.success(java.util.Collections.emptyList());
        }

        // 3. 查询权限详情
        List<SysPermission> permissions = sysPermissionService.listByIds(permissionIds);
        return Result.success(permissions);
    }


}
