package com.archer.cloud1.auth.dto.context;

import org.springframework.security.core.Authentication;

/**
 * 认证上下文
 *
 * @author Archer
 */
public class AuthenticationContextHolder {

	private static final ThreadLocal<Authentication> contextHolder = new ThreadLocal<>();

	public static Authentication getContext() {
		return contextHolder.get();
	}

	public static void setContext(Authentication context) {
		contextHolder.set(context);
	}

	public static void clearContext() {
		contextHolder.remove();
	}
}
