package com.xinxuan.retail.user.service;

import com.xinxuan.retail.common.result.PageResult;
import com.xinxuan.retail.user.dto.StaffPageRequest;
import com.xinxuan.retail.user.dto.StaffSaveRequest;
import com.xinxuan.retail.user.dto.StaffStatusRequest;
import com.xinxuan.retail.user.entity.SysUser;

import java.util.List;

/**
 * ClassName: StaffService Package: com.xinxuan.retail.user.service
 * Createtime:2026-03-31
 */
public interface StaffService {
    PageResult<SysUser> page(StaffPageRequest request);

    SysUser getStaffById(Long id);

    void saveOrUpdate(StaffSaveRequest request);

    void updateStatus(StaffStatusRequest request);

    void deleteStaff(Long id);

    /**
     * 给用户分配角色
     */
    void assignRoles(Long userId, List<Long> roleIds);

    /**
     * 重置密码
     */
    void resetPassword(Long id);

    /**
     * 批量删除
     */
    void batchDelete(List<Long> ids);
}
