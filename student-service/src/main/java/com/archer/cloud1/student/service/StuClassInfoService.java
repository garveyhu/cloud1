package com.archer.cloud1.student.service;

import com.archer.cloud1.student.domain.StuClassInfo;
import com.archer.cloud1.student.dto.query.StuClassInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuClassInfoSaveDTO;
import com.archer.cloud1.student.vo.StuClassInfoVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 班级信息表
 *
 * @author Archer
 */
public interface StuClassInfoService extends IService<StuClassInfo> {

	/**
	 * 新增班级信息表
	 *
	 * @param dto 班级信息表数据
	 */
	void insertData(StuClassInfoSaveDTO dto);

	/**
	 * 更新班级信息表
	 *
	 * @param dto 班级信息表数据
	 */
	void updateData(StuClassInfoSaveDTO dto);

	/**
	 * 删除班级信息表
	 *
	 * @param dto 班级信息表查询条件
	 */
	void deleteData(StuClassInfoQueryDTO dto);

	/**
	 * 查询班级信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 班级信息表VO
	 */
	StuClassInfoVO getData(StuClassInfoQueryDTO dto);

	/**
	 * 查询班级信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 班级信息表VO列表
	 */
	List<StuClassInfoVO> pageData(StuClassInfoQueryDTO dto);
}