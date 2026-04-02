package com.xinxuan.retail.user.service.impl;

import cn.hutool.db.PageResult;
import com.xinxuan.retail.common.result.Result;
import com.xinxuan.retail.user.dto.staffPageRequest;
import com.xinxuan.retail.user.entity.SysUser;
import org.springframework.stereotype.Service;

/**
 * ClassName: StaffService Package: com.xinxuan.retail.user.service.impl
 * Createtime:2026-03-31
 */
@Service
public interface StaffService {
    PageResult<SysUser> page(staffPageRequest request);

}
