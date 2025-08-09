package com.archer.cloud1.auth.dto.query;

import lombok.Data;

/**
 * 登录输入信息
 *
 * @author Archer
 */
@Data
public class LoginInfo {

	/**
	 * 用户名
	 */
	private String username;

	/**
	 * 用户密码
	 */
	private String password;
}
