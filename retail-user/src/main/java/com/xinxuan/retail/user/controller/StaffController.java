package com.xinxuan.retail.user.controller;

import com.xinxuan.retail.common.result.PageResult;
import com.xinxuan.retail.common.result.Result;
import com.xinxuan.retail.user.dto.BatchDeleteRequest;
import com.xinxuan.retail.user.dto.StaffPageRequest;
import com.xinxuan.retail.user.dto.StaffSaveRequest;
import com.xinxuan.retail.user.dto.StaffStatusRequest;
import com.xinxuan.retail.user.dto.AssignRoleRequest;
import com.xinxuan.retail.user.entity.SysUser;
import com.xinxuan.retail.user.service.StaffService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 员工管理 Controller
 */
@Api(tags = "员工管理")
@RestController
@RequestMapping("/user/staff")
public class StaffController {

    @Autowired
    StaffService staffService;

    /**
     * 分页查询员工列表
     */
    @ApiOperation("分页查询员工列表")
    @GetMapping("/page")
    public Result<PageResult<SysUser>> page(StaffPageRequest request){
        return Result.success(staffService.page(request));
    }

    /**
     * 查询员工详情
     */
    @ApiOperation("查询员工详情")
    @GetMapping("/{id}")
    public Result<SysUser> getStaffById(
            @ApiParam("员工 ID") @PathVariable Long id){
        return Result.success(staffService.getStaffById(id));
    }

    /**
     * 新增或修改员工
     */
    @ApiOperation("新增或修改员工")
    @PostMapping("/saveOrUpdate")
    public Result saveOrUpdate(
            @ApiParam("员工信息") @RequestBody @Validated StaffSaveRequest request){
        staffService.saveOrUpdate(request);
        return Result.success();
    }

    /**
     * 启用/禁用员工
     */
    @ApiOperation("启用/禁用员工")
    @PutMapping("/status")
    public Result updateStatus(
            @ApiParam("状态信息") @RequestBody @Validated StaffStatusRequest request){
        staffService.updateStatus(request);
        return Result.success();
    }

    /**
     * 删除员工
     */
    @ApiOperation("删除员工")
    @DeleteMapping("/{id}")
    public Result deleteStaff(
            @ApiParam("员工 ID") @PathVariable Long id){
        staffService.deleteStaff(id);
        return Result.success();
    }

    /**
     * 重置密码
     */
    @ApiOperation("重置员工密码")
    @PutMapping("/{id}/resetPassword")
    public Result resetPassword(
            @ApiParam("员工 ID") @PathVariable Long id){
        staffService.resetPassword(id);
        return Result.success("密码已重置为 123456");
    }

    /**
     * 批量删除员工
     */
    @ApiOperation("批量删除员工")
    @DeleteMapping("/batch")
    public Result batchDelete(
            @ApiParam("ID 列表") @RequestBody @Validated BatchDeleteRequest request){
        staffService.batchDelete(request.getIds());
        return Result.success();
    }

    /**
     * 给员工分配角色
     */
    @ApiOperation("给员工分配角色")
    @PostMapping("/assignRole")
    public Result assignRole(
            @ApiParam("分配角色请求") @RequestBody @Validated AssignRoleRequest request){
        staffService.assignRoles(request.getUserId(), request.getRoleIds());
        return Result.success();
    }
}