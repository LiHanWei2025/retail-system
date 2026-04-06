package com.xinxuan.retail.user.dto;

import lombok.Data;

import java.util.List;

/**
 * 给员工分配角色请求 DTO
 */
@Data
public class AssignRoleRequest {
    
    private Long userId;
    
    private List<Long> roleIds;
}
