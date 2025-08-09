package com.archer.cloud1.student.service;

import com.archer.cloud1.student.domain.StuStudentInfo;
import com.archer.cloud1.student.dto.query.StuStudentInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuStudentInfoSaveDTO;
import com.archer.cloud1.student.vo.StuStudentInfoVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 学生信息表
 *
 * @author Archer
 */
public interface StuStudentInfoService extends IService<StuStudentInfo> {

	/**
	 * 新增学生信息表
	 *
	 * @param dto 学生信息表数据
	 */
	void insertData(StuStudentInfoSaveDTO dto);

	/**
	 * 更新学生信息表
	 *
	 * @param dto 学生信息表数据
	 */
	void updateData(StuStudentInfoSaveDTO dto);

	/**
	 * 删除学生信息表
	 *
	 * @param dto 学生信息表查询条件
	 */
	void deleteData(StuStudentInfoQueryDTO dto);

	/**
	 * 查询学生信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 学生信息表VO
	 */
	StuStudentInfoVO getData(StuStudentInfoQueryDTO dto);

	/**
	 * 查询学生信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 学生信息表VO列表
	 */
	List<StuStudentInfoVO> pageData(StuStudentInfoQueryDTO dto);
}