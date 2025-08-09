package com.archer.cloud1.auth.service.impl;

import com.archer.cloud1.auth.domain.SysUser;
import com.archer.cloud1.auth.service.SysUserService;
import com.archer.cloud1.common.entity.LoginUser;
import com.archer.cloud1.common.exception.CustomException;
import com.archer.cloud1.common.utils.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 用户认证授权服务
 *
 * @author Archer
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	@Resource
	private SysUserService sysUserService;

	@Resource
	private PasswordService passwordService;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// step 1 查询数据库
		SysUser user = sysUserService.getOne(Wrappers.<SysUser>lambdaQuery()
				.eq(SysUser::getUserName, username));
		checkUser(user);
		// step 2 认证
		passwordService.validate(user);
		// step 3 授权
		return new LoginUser(user.getId(), BeanUtil.convertBean(user, com.archer.cloud1.common.feign.admin.domain.SysUser.class));
	}

	private void checkUser(SysUser user) {
		if (Objects.isNull(user)) {
			throw new CustomException("用户不存在");
		}
		if (user.getDelFlag() != null && user.getDelFlag().equals("1")) {
			throw new CustomException("用户已被删除");
		}
		if (user.getStatus() != null && user.getStatus().equals("1")) {
			throw new CustomException("用户已被停用");
		}
	}
}
