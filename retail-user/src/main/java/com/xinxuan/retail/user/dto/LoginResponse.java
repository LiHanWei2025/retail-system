package com.xinxuan.retail.user.dto;

import lombok.Builder;
import lombok.Data;

/**
 * ClassName: LoginResponse Package: com.xinxuan.retail.user.dto
 * Createtime:2026-03-31
 */
@Data
@Builder
public class LoginResponse {
    private Long userId;
    private String username;
    private String realName;
    private String phone;
    private String avatar;
    private String token;

}
