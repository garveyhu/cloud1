package com.archer.cloud1.common.utils;

import com.archer.cloud1.common.context.SecurityContextHolder;
import com.archer.cloud1.common.entity.LoginUser;

import java.util.Optional;

/**
 * 用户工具
 *
 * @author Archer
 */
public class UserUtil {

	public static LoginUser getUser() {
		return SecurityContextHolder.getContext().getLoginUser();
	}

	public static Long getUserId() {
		return Optional.ofNullable(getUser())
				.map(LoginUser::getUserId)
				.orElse(null);
	}
}
