package com.archer.cloud1.student.controller;

import com.archer.cloud1.student.service.StuClassInfoService;
import com.archer.cloud1.student.dto.query.StuClassInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuClassInfoSaveDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.archer.cloud1.common.vo.ResultVO;

/**
 * 班级信息表
 *
 * @author Archer
 */
@Api(tags = "班级信息表")
@RestController
@RequestMapping("/stuClassInfo")
public class StuClassInfoController {

	@Resource
	private StuClassInfoService stuClassInfoService;

	@ApiOperation(value = "新增班级信息表")
	@PostMapping("/insert")
	public ResultVO<?> insert(@RequestBody StuClassInfoSaveDTO dto) {
		stuClassInfoService.insertData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "更新班级信息表")
	@PostMapping("/update")
	public ResultVO<?> update(@RequestBody StuClassInfoSaveDTO dto) {
		stuClassInfoService.updateData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "删除班级信息表")
	@PostMapping("/delete")
	public ResultVO<?> delete(@RequestBody StuClassInfoQueryDTO dto) {
		stuClassInfoService.deleteData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "查询班级信息表（id）")
	@PostMapping("/get")
	public ResultVO<?> get(@RequestBody StuClassInfoQueryDTO dto) {
		return ResultVO.success(stuClassInfoService.getData(dto));
	}

	@ApiOperation(value = "查询班级信息表（分页）")
	@PostMapping("/page")
	public ResultVO<?> page(@RequestBody StuClassInfoQueryDTO dto) {
		return ResultVO.page(stuClassInfoService.pageData(dto));
	}
}