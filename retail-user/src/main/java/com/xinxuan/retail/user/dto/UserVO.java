package com.xinxuan.retail.user.dto;

import com.xinxuan.retail.user.entity.SysRole;
import com.xinxuan.retail.user.entity.SysPermission;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 用户信息 VO（包含角色和权限）
 */
@Data
public class UserVO {
    
    private Long id;
    
    private String username;
    
    private String realName;
    
    private String phone;
    
    private String avatar;
    
    private Integer status;
    
    private Date createTime;
    
    /**
     * 用户角色列表
     */
    private List<SysRole> roles;
    
    /**
     * 用户权限列表
     */
    private List<SysPermission> permissions;
}
