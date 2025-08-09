package com.archer.cloud1.auth.service;

import com.archer.cloud1.auth.dto.query.LoginInfo;
import com.archer.cloud1.auth.vo.LoginResult;

/**
 * 登录接口
 *
 * @author Archer
 */
public interface LoginService {

	/**
	 * 账号密码登录
	 *
	 * @param info 登录信息
	 * @return 登录结果
	 */
	LoginResult login(LoginInfo info);

	/**
	 * 退出登录
	 */
	void logout();
}