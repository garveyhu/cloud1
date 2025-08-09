package com.archer.cloud1.student.controller;

import com.archer.cloud1.student.service.StuSchoolInfoService;
import com.archer.cloud1.student.dto.query.StuSchoolInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuSchoolInfoSaveDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.archer.cloud1.common.vo.ResultVO;

/**
 * 学校信息表
 *
 * @author Archer
 */
@Api(tags = "学校信息表")
@RestController
@RequestMapping("/stuSchoolInfo")
public class StuSchoolInfoController {

	@Resource
	private StuSchoolInfoService stuSchoolInfoService;

	@ApiOperation(value = "新增学校信息表")
	@PostMapping("/insert")
	public ResultVO<?> insert(@RequestBody StuSchoolInfoSaveDTO dto) {
		stuSchoolInfoService.insertData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "更新学校信息表")
	@PostMapping("/update")
	public ResultVO<?> update(@RequestBody StuSchoolInfoSaveDTO dto) {
		stuSchoolInfoService.updateData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "删除学校信息表")
	@PostMapping("/delete")
	public ResultVO<?> delete(@RequestBody StuSchoolInfoQueryDTO dto) {
		stuSchoolInfoService.deleteData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "查询学校信息表（id）")
	@PostMapping("/get")
	public ResultVO<?> get(@RequestBody StuSchoolInfoQueryDTO dto) {
		return ResultVO.success(stuSchoolInfoService.getData(dto));
	}

	@ApiOperation(value = "查询学校信息表（分页）")
	@PostMapping("/page")
	public ResultVO<?> page(@RequestBody StuSchoolInfoQueryDTO dto) {
		return ResultVO.page(stuSchoolInfoService.pageData(dto));
	}
}