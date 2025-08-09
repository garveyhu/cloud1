package com.archer.cloud1.auth.vo;

import lombok.Builder;
import lombok.Data;

/**
 * 登录结果
 *
 * @author Archer
 */
@Builder
@Data
public class LoginResult {

	/**
	 * Token
	 */
	private String token;
}
