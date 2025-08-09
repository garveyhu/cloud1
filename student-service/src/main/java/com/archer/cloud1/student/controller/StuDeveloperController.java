package com.archer.cloud1.student.controller;

import com.archer.cloud1.common.feign.admin.dto.query.SysUserQueryDTO;
import com.archer.cloud1.common.feign.admin.dto.save.SysUserSaveDTO;
import com.archer.cloud1.common.vo.ResultVO;
import com.archer.cloud1.student.service.impl.StuDeveloperService;
import io.swagger.annotations.Api;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 学生服务-开发者控制器
 *
 * @author Archer
 */
@Api(tags = "学生服务-开发者控制器")
@RestController
@RequestMapping("/stuDeveloper")
public class StuDeveloperController {
	@Resource
	private StuDeveloperService stuDeveloperService;

	@PostMapping("/addUser")
	public ResultVO<?> addUser(@RequestBody SysUserSaveDTO dto) {
		return stuDeveloperService.addUser(dto);
	}

	@PostMapping("/getUser")
	public ResultVO<?> getUser(@RequestBody SysUserQueryDTO dto) {
		return stuDeveloperService.getUser(dto);
	}
}
