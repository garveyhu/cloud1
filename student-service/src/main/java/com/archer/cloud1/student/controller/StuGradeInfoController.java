package com.archer.cloud1.student.controller;

import com.archer.cloud1.student.service.StuGradeInfoService;
import com.archer.cloud1.student.dto.query.StuGradeInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuGradeInfoSaveDTO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.archer.cloud1.common.vo.ResultVO;

/**
 * 年级信息表
 *
 * @author Archer
 */
@Api(tags = "年级信息表")
@RestController
@RequestMapping("/stuGradeInfo")
public class StuGradeInfoController {

	@Resource
	private StuGradeInfoService stuGradeInfoService;

	@ApiOperation(value = "新增年级信息表")
	@PostMapping("/insert")
	public ResultVO<?> insert(@RequestBody StuGradeInfoSaveDTO dto) {
		stuGradeInfoService.insertData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "更新年级信息表")
	@PostMapping("/update")
	public ResultVO<?> update(@RequestBody StuGradeInfoSaveDTO dto) {
		stuGradeInfoService.updateData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "删除年级信息表")
	@PostMapping("/delete")
	public ResultVO<?> delete(@RequestBody StuGradeInfoQueryDTO dto) {
		stuGradeInfoService.deleteData(dto);
		return ResultVO.success();
	}

	@ApiOperation(value = "查询年级信息表（id）")
	@PostMapping("/get")
	public ResultVO<?> get(@RequestBody StuGradeInfoQueryDTO dto) {
		return ResultVO.success(stuGradeInfoService.getData(dto));
	}

	@ApiOperation(value = "查询年级信息表（分页）")
	@PostMapping("/page")
	public ResultVO<?> page(@RequestBody StuGradeInfoQueryDTO dto) {
		return ResultVO.page(stuGradeInfoService.pageData(dto));
	}
}