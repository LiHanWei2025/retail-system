package com.xinxuan.retail.user.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.common.exception.BusinessException;
import com.xinxuan.retail.common.result.PageResult;
import com.xinxuan.retail.common.result.ResultCode;
import com.xinxuan.retail.user.dto.StaffPageRequest;
import com.xinxuan.retail.user.dto.StaffSaveRequest;
import com.xinxuan.retail.user.dto.StaffStatusRequest;
import com.xinxuan.retail.user.entity.SysUser;
import com.xinxuan.retail.user.mapper.SysUserMapper;
import com.xinxuan.retail.user.service.StaffService;
import com.xinxuan.retail.user.service.SysUserRoleService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.List;

/**
 * ClassName: StaffServiceImpl Package: com.xinxuan.retail.user.service.impl
 * Createtime:2026-03-31
 */
@Service
public class StaffServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements StaffService {


    @Autowired
    SysUserMapper userMapper;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    SysUserRoleService sysUserRoleService;

    @Override
    public PageResult<SysUser> page(StaffPageRequest request) {
        // 1. 创建分页对象，告诉 MyBatis-Plus 查第几页、每页几条
        Page<SysUser> page = new Page<>(request.getPageNum(), request.getPageSize());

        // 2. 创建查询条件
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();

        // 有传 username 才加这个条件，没传就不加（模糊查询）
        wrapper.like(StringUtils.hasText(request.getUsername()),
                SysUser::getUsername, request.getUsername());

        // 有传 realName 才加这个条件
        wrapper.like(StringUtils.hasText(request.getRealName()),
                SysUser::getRealName, request.getRealName());

        // 有传 status 才加这个条件
        wrapper.eq(request.getStatus() != null,
                SysUser::getStatus, request.getStatus());

        // 密码不返回给前端
        wrapper.select(SysUser.class, field -> !field.getColumn().equals("password"));

        // 3. 执行分页查询
        Page<SysUser> result = this.baseMapper.selectPage(page, wrapper);

        // 4. 封装返回结果（包含完整的分页信息）
        PageResult<SysUser> pageResult = new PageResult<>();
        pageResult.setTotal(result.getTotal());
        pageResult.setList(result.getRecords());
        pageResult.setPageNum(result.getCurrent());
        pageResult.setPageSize(result.getSize());
        pageResult.setPages(result.getPages());
        
        return pageResult;
    }

    @Override
    public SysUser getStaffById(Long id) {
        SysUser sysUser = userMapper.selectById(id);
        if(sysUser == null){
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(),"员工不存在");
        }
        //密码不返回
        sysUser.setPassword(null);
        return sysUser;

    }

    @Override
    public void saveOrUpdate(StaffSaveRequest request) {
        if(request.getId() == null){
            //新增
            if (!StringUtils.hasText(request.getPassword())) {
                throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "新增员工时密码不能为空");
            }
            LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(SysUser::getUsername,request.getUsername());
            if(userMapper.selectCount(wrapper) > 0){
                throw new BusinessException(ResultCode.PARAM_ERROR.getCode(),"用户名已存在");
            }
            //2.密码加密
            SysUser user = new SysUser();
            BeanUtils.copyProperties(request,user);
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            userMapper.insert(user);
        }else {
            SysUser user = userMapper.selectById(request.getId());
            if(user == null){
                throw new BusinessException(ResultCode.PARAM_ERROR.getCode(),"员工不存在");
            }
            BeanUtils.copyProperties(request,user);
            //updateById 在更新时，如果字段值为null 则跳过不过更新 有值才更新
            user.setUsername(null);
            user.setPassword(null);
            userMapper.updateById(user);
        }
    }

    @Override
    public void updateStatus(StaffStatusRequest request) {
        // 先查询用户是否存在
        SysUser existUser = userMapper.selectById(request.getId());
        if (existUser == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "员工不存在");
        }
        
        // 使用 LambdaUpdateWrapper 只更新 status 字段，避免其他 NOT NULL 字段的问题
        LambdaUpdateWrapper<SysUser> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(SysUser::getId, request.getId())
               .set(SysUser::getStatus, request.getStatus());
        
        int result = userMapper.update(null, wrapper);
        if (result == 0) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "员工状态更新失败");
        }
    }

    //删除
    @Override
    public void deleteStaff(Long id) {

        SysUser sysUser = userMapper.selectById(id);
        if(sysUser == null){
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(),"员工不存在");
        }
        userMapper.deleteById(id);
    }

    @Override
    public void assignRoles(Long userId, List<Long> roleIds) {
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "用户不存在");
        }
        sysUserRoleService.assignRoles(userId, roleIds);
    }

    @Override
    public void resetPassword(Long id) {
        SysUser user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "用户不存在");
        }
        // 重置为默认密码 123456
        user.setPassword(passwordEncoder.encode("123456"));
        userMapper.updateById(user);
    }

    @Override
    public void batchDelete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "删除 ID 列表不能为空");
        }
        userMapper.deleteBatchIds(ids);
    }


}
