package com.xinxuan.retail.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xinxuan.retail.user.entity.SysUserRole;
import com.xinxuan.retail.user.mapper.SysUserRoleMapper;
import com.xinxuan.retail.user.service.SysUserRoleService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
* @author 16102
* @description 针对表【sys_user_role(用户角色关联表)】的数据库操作 Service 实现
* @createDate 2026-03-30 18:48:22
*/
@Service
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole>
    implements SysUserRoleService{

    @Override
    public void assignRoles(Long userId, List<Long> roleIds) {
        // 1. 删除用户原有角色
        LambdaQueryWrapper<SysUserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUserRole::getUserId, userId);
        this.remove(wrapper);

        // 2. 添加新角色
        if (!CollectionUtils.isEmpty(roleIds)) {
            List<SysUserRole> userRoles = roleIds.stream()
                    .map(roleId -> {
                        SysUserRole ur = new SysUserRole();
                        ur.setUserId(userId);
                        ur.setRoleId(roleId);
                        return ur;
                    })
                    .collect(Collectors.toList());
            this.saveBatch(userRoles);
        }
    }

    @Override
    public List<Long> getRoleIdsByUserId(Long userId) {
        LambdaQueryWrapper<SysUserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUserRole::getUserId, userId);
        List<SysUserRole> list = this.list(wrapper);
        
        return list.stream()
                .map(SysUserRole::getRoleId)
                .collect(Collectors.toList());
    }
}




