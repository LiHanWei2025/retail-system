package com.xinxuan.retail.user.dto;

import lombok.Data;

/**
 * ClassName: StaffPageRequest Package: com.xinxuan.retail.user.dto
 * Createtime:2026-03-31
 */
@Data
public class StaffPageRequest {
    private Integer pageNum = 1 ;
    private Integer pageSize = 10;
    private String username;
    private String realName;
    private Integer status;
}
