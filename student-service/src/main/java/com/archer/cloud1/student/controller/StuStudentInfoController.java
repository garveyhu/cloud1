package com.archer.cloud1.student.controller;

import com.archer.cloud1.student.service.StuStudentInfoService;
import com.archer.cloud1.student.dto.query.StuStudentInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuStudentInfoSaveDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.archer.cloud1.common.vo.ResultVO;

/**
 * 学生信息表
 *
 * @author Archer
 */
@Api(tags = "学生信息表")
@RestController
@RequestMapping("/stuStudentInfo")
public class StuStudentInfoController {

	@Resource
	private StuStudentInfoService stuStudentInfoService;

	@ApiOperation(value = "新增学生信息表")
	@PostMapping("/insert")
	public ResultVO<?> insert(@RequestBody StuStudentInfoSaveDTO dto) {
		stuStudentInfoService.insertData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "更新学生信息表")
	@PostMapping("/update")
	public ResultVO<?> update(@RequestBody StuStudentInfoSaveDTO dto) {
		stuStudentInfoService.updateData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "删除学生信息表")
	@PostMapping("/delete")
	public ResultVO<?> delete(@RequestBody StuStudentInfoQueryDTO dto) {
		stuStudentInfoService.deleteData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "查询学生信息表（id）")
	@PostMapping("/get")
	public ResultVO<?> get(@RequestBody StuStudentInfoQueryDTO dto) {
		return ResultVO.success(stuStudentInfoService.getData(dto));
	}

	@ApiOperation(value = "查询学生信息表（分页）")
	@PostMapping("/page")
	public ResultVO<?> page(@RequestBody StuStudentInfoQueryDTO dto) {
		return ResultVO.page(stuStudentInfoService.pageData(dto));
	}
}