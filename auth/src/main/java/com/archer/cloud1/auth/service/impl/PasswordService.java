package com.archer.cloud1.auth.service.impl;

import com.archer.cloud1.auth.domain.SysUser;
import com.archer.cloud1.auth.dto.context.AuthenticationContextHolder;
import com.archer.cloud1.common.exception.CustomException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 密码服务
 *
 * @author Archer
 */
@Service
public class PasswordService {

	/**
	 * 认证
	 *
	 * @param user 用户信息
	 */
	public void validate(SysUser user) {
		Authentication usernamePasswordAuthenticationToken = AuthenticationContextHolder.getContext();
		String password = usernamePasswordAuthenticationToken.getCredentials().toString();

		if (!new BCryptPasswordEncoder().matches(password, user.getPassword())) {
			throw new CustomException("密码错误");
		}
	}
}
