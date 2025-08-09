package com.archer.cloud1.auth.controller;

import com.archer.cloud1.auth.dto.query.LoginInfo;
import com.archer.cloud1.auth.service.LoginService;
import com.archer.cloud1.common.vo.ResultVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 登录管理
 *
 * @author Archer
 */
@Api("登录管理")
@RestController
@RequestMapping("")
public class LoginController {

	@Resource
	private LoginService loginService;

	@ApiOperation(value = "账号密码登录")
	@PostMapping("/login")
	public ResultVO<?> login(@Validated @RequestBody LoginInfo info) {
		return ResultVO.success(loginService.login(info));
	}

	@ApiOperation(value = "退出登录")
	@PostMapping("/user/logout")
	public ResultVO<?> logout() {
		loginService.logout();
		return ResultVO.success();
	}
}
