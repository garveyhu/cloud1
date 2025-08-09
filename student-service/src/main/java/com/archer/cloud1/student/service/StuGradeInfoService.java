package com.archer.cloud1.student.service;

import com.archer.cloud1.student.domain.StuGradeInfo;
import com.archer.cloud1.student.dto.query.StuGradeInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuGradeInfoSaveDTO;
import com.archer.cloud1.student.vo.StuGradeInfoVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 年级信息表
 *
 * @author Archer
 */
public interface StuGradeInfoService extends IService<StuGradeInfo> {

	/**
	 * 新增年级信息表
	 *
	 * @param dto 年级信息表数据
	 */
	void insertData(StuGradeInfoSaveDTO dto);

	/**
	 * 更新年级信息表
	 *
	 * @param dto 年级信息表数据
	 */
	void updateData(StuGradeInfoSaveDTO dto);

	/**
	 * 删除年级信息表
	 *
	 * @param dto 年级信息表查询条件
	 */
	void deleteData(StuGradeInfoQueryDTO dto);

	/**
	 * 查询年级信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 年级信息表VO
	 */
	StuGradeInfoVO getData(StuGradeInfoQueryDTO dto);

	/**
	 * 查询年级信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 年级信息表VO列表
	 */
	List<StuGradeInfoVO> pageData(StuGradeInfoQueryDTO dto);
}