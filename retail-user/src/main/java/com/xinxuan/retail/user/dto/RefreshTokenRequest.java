package com.xinxuan.retail.user.dto;

import lombok.Data;
import org.springframework.util.StringUtils;

import javax.validation.constraints.NotBlank;

@Data
public class RefreshTokenRequest {

	@NotBlank(message = "token不能为空")
	private String token;

	public String extractToken() {
		String value = token == null ? null : token.trim();
		// 兼容误传带引号的字符串："\"xxx\""
		if (StringUtils.hasText(value) && value.length() > 1
				&& value.startsWith("\"") && value.endsWith("\"")) {
			value = value.substring(1, value.length() - 1).trim();
			//去除首尾空格
			//startsWith去掉外层引号  有些前端传的内容"\"token123\""
		}
		return value;
	}
}
