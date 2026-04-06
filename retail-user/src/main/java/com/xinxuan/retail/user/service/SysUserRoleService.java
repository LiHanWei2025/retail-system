package com.xinxuan.retail.user.service;

import com.xinxuan.retail.user.entity.SysUserRole;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 16102
* @description 针对表【sys_user_role(用户角色关联表)】的数据库操作 Service
* @createDate 2026-03-30 18:48:22
*/
public interface SysUserRoleService extends IService<SysUserRole> {

    /**
     * 给用户分配角色
     */
    void assignRoles(Long userId, List<Long> roleIds);

    /**
     * 查询用户的角色列表
     */
    List<Long> getRoleIdsByUserId(Long userId);
}
