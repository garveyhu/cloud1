package com.archer.cloud1.admin.controller;

import com.archer.cloud1.admin.service.SysUserService;
import com.archer.cloud1.admin.dto.query.SysUserQueryDTO;
import com.archer.cloud1.admin.dto.save.SysUserSaveDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.archer.cloud1.common.vo.ResultVO;

/**
 * 用户信息表
 *
 * @author Archer
 */
@Api(tags = "用户信息表")
@RestController
@RequestMapping("/sysUser")
public class SysUserController {

	@Resource
	private SysUserService sysUserService;

	@ApiOperation(value = "新增用户信息表")
	@PostMapping("/insert")
	public ResultVO<?> insert(@RequestBody SysUserSaveDTO dto) {
		sysUserService.insertData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "更新用户信息表")
	@PostMapping("/update")
	public ResultVO<?> update(@RequestBody SysUserSaveDTO dto) {
		sysUserService.updateData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "删除用户信息表")
	@PostMapping("/delete")
	public ResultVO<?> delete(@RequestBody SysUserQueryDTO dto) {
		sysUserService.deleteData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "查询用户信息表（id）")
	@PostMapping("/get")
	public ResultVO<?> get(@RequestBody SysUserQueryDTO dto) {
		return ResultVO.success(sysUserService.getData(dto));
	}

	@ApiOperation(value = "查询用户信息表（分页）")
	@PostMapping("/page")
	public ResultVO<?> page(@RequestBody SysUserQueryDTO dto) {
		return ResultVO.page(sysUserService.pageData(dto));
	}
}