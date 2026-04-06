package com.xinxuan.retail.user.dto;

import lombok.Data;

/**
 * 用户信息请求 DTO
 */
@Data
public class UserProfileRequest {
    
    private String realName;
    
    private String phone;
    
    private String avatar;
}
