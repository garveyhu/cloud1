package com.archer.cloud1.student.service;

import com.archer.cloud1.student.domain.StuSchoolInfo;
import com.archer.cloud1.student.dto.query.StuSchoolInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuSchoolInfoSaveDTO;
import com.archer.cloud1.student.vo.StuSchoolInfoVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 学校信息表
 *
 * @author Archer
 */
public interface StuSchoolInfoService extends IService<StuSchoolInfo> {

	/**
	 * 新增学校信息表
	 *
	 * @param dto 学校信息表数据
	 */
	void insertData(StuSchoolInfoSaveDTO dto);

	/**
	 * 更新学校信息表
	 *
	 * @param dto 学校信息表数据
	 */
	void updateData(StuSchoolInfoSaveDTO dto);

	/**
	 * 删除学校信息表
	 *
	 * @param dto 学校信息表查询条件
	 */
	void deleteData(StuSchoolInfoQueryDTO dto);

	/**
	 * 查询学校信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 学校信息表VO
	 */
	StuSchoolInfoVO getData(StuSchoolInfoQueryDTO dto);

	/**
	 * 查询学校信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 学校信息表VO列表
	 */
	List<StuSchoolInfoVO> pageData(StuSchoolInfoQueryDTO dto);
}