package com.xinxuan.retail.user.dto;


import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * ClassName: StaffSaveRequest Package: com.xinxuan.retail.user.dto
 * Createtime:2026-03-31
 */
@Data
public class StaffSaveRequest {

    private Long id;
    
    @NotBlank(message = "用户名不能为空")
    @Size(max = 64, message = "用户名长度不能超过64")
    private String username;
    
    @Size(min = 6, max = 64, message = "密码长度需在6到64之间")
    private String password;  
    
    @NotBlank(message = "姓名不能为空")
    @Size(max = 64, message = "姓名长度不能超过64")
    private String realName;

    @Size(max = 20, message = "手机号长度不能超过20")
    private String phone;

    @Size(max = 255, message = "头像地址长度不能超过255")
    private String avatar;

    @NotNull(message = "状态不能为空")
    private Integer status;

}
