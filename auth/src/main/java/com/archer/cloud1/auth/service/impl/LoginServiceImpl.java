package com.archer.cloud1.auth.service.impl;

import com.archer.cloud1.auth.dto.context.AuthenticationContextHolder;
import com.archer.cloud1.auth.dto.query.LoginInfo;
import com.archer.cloud1.auth.vo.LoginResult;
import com.archer.cloud1.auth.service.LoginService;
import com.archer.cloud1.common.entity.LoginUser;
import com.archer.cloud1.common.exception.CustomException;
import com.archer.cloud1.common.utils.UserUtil;
import jakarta.annotation.Resource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * 登录实现
 * 
 * @author Archer
 */
@Service
public class LoginServiceImpl implements LoginService {

	@Resource
	private AuthenticationManager authenticationManager;

	@Resource
	private TokenService tokenService;

	/**
	 * 账号密码登录
	 *
	 * @param info 登录信息
	 * @return 登录结果
	 */
	@Override
	public LoginResult login(LoginInfo info) {
		// step 1 用户认证
		UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(info.getUsername(), info.getPassword());
		AuthenticationContextHolder.setContext(authenticationToken);
		Authentication authentication;
		try {
			authentication = authenticationManager.authenticate(authenticationToken);
		} catch (Exception e) {
			throw new CustomException(e.getMessage());
		}
		AuthenticationContextHolder.clearContext();

		// step 2 token颁发
		LoginUser loginUser = (LoginUser) authentication.getPrincipal();
		String token = tokenService.createToken(loginUser);

		return LoginResult.builder().token(token).build();
	}

	/**
	 * 退出登录
	 */
	@Override
	public void logout() {
		tokenService.deleteToken(UserUtil.getUser().getTokenId());
	}
}