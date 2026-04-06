package com.xinxuan.retail.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

/**
 * 权限表
 * @TableName sys_permission
 */
@TableName(value ="sys_permission")
@Data
public class SysPermission {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 父级ID（树形结构）
     */
    private Long parentId;

    /**
     * 权限名称
     */
    private String permName;

    /**
     * 权限编码（如 product:add）
     */
    private String permCode;

    /**
     * 类型 1菜单 2按钮
     */
    private Integer type;

    /**
     * 前端路由路径
     */
    private String path;

    /**
     * 排序
     */
    private Integer sort;


    @TableField(exist = false) // 数据库没有这个字段
    private List<SysPermission> children;
}