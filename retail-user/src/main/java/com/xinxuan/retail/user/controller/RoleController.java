package com.xinxuan.retail.user.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xinxuan.retail.common.exception.BusinessException;
import com.xinxuan.retail.common.result.Result;
import com.xinxuan.retail.common.result.ResultCode;
import com.xinxuan.retail.user.dto.RoleAssignRequest;
import com.xinxuan.retail.user.entity.SysRole;
import com.xinxuan.retail.user.entity.SysRolePermission;
import com.xinxuan.retail.user.entity.SysUserRole;
import com.xinxuan.retail.user.service.SysRolePermissionService;
import com.xinxuan.retail.user.service.SysRoleService;
import com.xinxuan.retail.user.service.SysUserRoleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 角色管理 Controller
 */
@Api(tags = "角色管理")
@RestController
@RequestMapping("/user/role")
public class RoleController {

    @Autowired
    SysRoleService sysRoleService;
    
    @Autowired
    SysUserRoleService sysUserRoleService;
    
    @Autowired
    SysRolePermissionService sysRolePermissionService;

    /**
     * 查询所有角色
     */
    @ApiOperation("查询所有角色")
    @GetMapping("/list")
    public Result<List<SysRole>> list() {
        return Result.success(sysRoleService.list());
    }

    /**
     * 新增或修改角色
     */
    @ApiOperation("新增或修改角色")
    @PostMapping("/saveOrUpdate")
    public Result<?> saveOrUpdate(
            @ApiParam("角色信息") @RequestBody SysRole role) {
        // 验证必填字段
        if (!StringUtils.hasText(role.getRoleName())) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "角色名称不能为空");
        }
        if (!StringUtils.hasText(role.getRoleCode())) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "角色编码不能为空");
        }
        
        // 检查角色编码是否已存在（新增时）
        if (role.getId() == null) {
            long count = sysRoleService.count(
                new LambdaQueryWrapper<SysRole>()
                    .eq(SysRole::getRoleCode, role.getRoleCode()));
            if (count > 0) {
                throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "角色编码已存在");
            }
        }
        
        sysRoleService.saveOrUpdate(role);
        return Result.success();
    }

    /**
     * 删除角色
     */
    @ApiOperation("删除角色")
    @DeleteMapping("/{id}")
    public Result<?> delete(
            @ApiParam("角色 ID") @PathVariable Long id) {
        long count = sysUserRoleService.count(
                new LambdaQueryWrapper<SysUserRole>()
                        .eq(SysUserRole::getRoleId, id));
        if (count > 0) {
            throw new BusinessException(
                    ResultCode.PARAM_ERROR.getCode(), "该角色下还有员工，不能删除");
        }
        sysRoleService.removeById(id);
        return Result.success();
    }

    /**
     * 给角色分配权限
     * //NotYet
     */
    @ApiOperation("给角色分配权限")
    @PostMapping("/assign")
    @Transactional(rollbackFor = Exception.class)
    public Result<?> assign(
            @ApiParam("分配权限请求") @RequestBody @Validated RoleAssignRequest request) {
        // 先删除原有权限
        sysRolePermissionService.remove(
                new LambdaQueryWrapper<SysRolePermission>()
                        .eq(SysRolePermission::getRoleId, request.getRoleId()));
        // 再批量插入新权限
        if (request.getPermissionIds() != null
                && !request.getPermissionIds().isEmpty()) {
            List<SysRolePermission> list = request.getPermissionIds().stream()
                    .map(permissionId -> {
                        SysRolePermission rp = new SysRolePermission();
                        rp.setRoleId(request.getRoleId());
                        rp.setPermissionId(permissionId);
                        return rp;
                    }).collect(Collectors.toList());
            sysRolePermissionService.saveBatch(list);
        }
        return Result.success();
    }

    /**
     * 查询角色详情（包含权限列表）
     */
    @ApiOperation("查询角色详情")
    @GetMapping("/{id}")
    public Result<SysRole> getRoleById(
            @ApiParam("角色 ID") @PathVariable Long id) {
        SysRole role = sysRoleService.getById(id);
        if (role == null) {
            throw new BusinessException(ResultCode.PARAM_ERROR.getCode(), "角色不存在");
        }
        return Result.success(role);
    }

    /**
     * 查询角色的权限列表
     */
    @ApiOperation("查询角色的权限列表")
    @GetMapping("/{id}/permissions")
    public Result<List<SysRolePermission>> getRolePermissions(
            @ApiParam("角色 ID") @PathVariable Long id) {
        LambdaQueryWrapper<SysRolePermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysRolePermission::getRoleId, id);
        List<SysRolePermission> list = sysRolePermissionService.list(wrapper);
        return Result.success(list);
    }

    /**
     * 查询用户的角色列表
     */
    @ApiOperation("查询用户的角色列表")
    @GetMapping("/user/{userId}")
    public Result<List<SysRole>> getUserRoles(
            @ApiParam("用户 ID") @PathVariable Long userId) {
        List<Long> roleIds = sysUserRoleService.getRoleIdsByUserId(userId);
        if (roleIds == null || roleIds.isEmpty()) {
            return Result.success(java.util.Collections.emptyList());
        }
        List<SysRole> roles = sysRoleService.listByIds(roleIds);
        return Result.success(roles);
    }
}
