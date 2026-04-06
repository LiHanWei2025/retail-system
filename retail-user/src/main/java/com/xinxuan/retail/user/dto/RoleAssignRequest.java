package com.xinxuan.retail.user.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * ClassName: RoleAssignRequest Package: com.xinxuan.retail.user.dto
 * Createtime:2026-03-31
 */
@Data
public class RoleAssignRequest {

    @NotNull(message = "角色ID不能为空")
    private Long roleId;

    private List<Long> permissionIds;
}
