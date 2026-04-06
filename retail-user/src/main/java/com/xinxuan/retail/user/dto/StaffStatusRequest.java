package com.xinxuan.retail.user.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;


/**
 * ClassName: StaffStatusRequest Package: com.xinxuan.retail.user.dto
 * Createtime:2026-03-31
 */
@Data
public class StaffStatusRequest {

    @NotNull(message = "员工ID不能为空")
    private Long id;

    @NotNull(message = "状态不能为空")
    private Integer status;
}
