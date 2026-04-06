package com.xinxuan.retail.user.dto;

import lombok.Data;
import org.springframework.util.StringUtils;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class PermissionSaveRequest {
	private Long id;
	private Long parentId;

	// 兼容两种命名：permissionName / permName
	private String permissionName;
	private String permName;

	// 兼容两种命名：permissionCode / permCode
	private String permissionCode;
	private String permCode;

	@NotNull(message = "类型不能为空")
	private Integer type; // 1菜单 2按钮

	private String path;
	private Integer sort;

	public String getResolvedName() {
		return StringUtils.hasText(permName) ? permName : permissionName;
	}

	public String getResolvedCode() {
		return StringUtils.hasText(permCode) ? permCode : permissionCode;
	}
}
