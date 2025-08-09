package com.archer.cloud1.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.student.domain.StuStudentInfo;
import com.archer.cloud1.student.dto.query.StuStudentInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuStudentInfoSaveDTO;
import com.archer.cloud1.student.vo.StuStudentInfoVO;
import com.archer.cloud1.student.service.StuStudentInfoService;
import com.archer.cloud1.student.mapper.StuStudentInfoMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 学生信息表
 *
 * @author Archer
 */
@Service
public class StuStudentInfoServiceImpl extends ServiceImpl<StuStudentInfoMapper, StuStudentInfo> implements StuStudentInfoService {

	/**
	 * 新增学生信息表
	 *
	 * @param dto 学生信息表数据
	 */
	@Override
	public void insertData(StuStudentInfoSaveDTO dto) {
		this.save(BeanUtil.convertBean(dto, StuStudentInfo.class));
	}

	/**
	 * 更新学生信息表
	 *
	 * @param dto 学生信息表数据
	 */
	@Override
	public void updateData(StuStudentInfoSaveDTO dto) {
		this.updateById(BeanUtil.convertBean(dto, StuStudentInfo.class));
	}

	/**
	 * 删除学生信息表
	 *
	 * @param dto 学生信息表查询条件
	 */
	@Override
	public void deleteData(StuStudentInfoQueryDTO dto) {
		this.removeById(dto.getId());
	}

	/**
	 * 查询学生信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 学生信息表VO
	 */
	@Override
	public StuStudentInfoVO getData(StuStudentInfoQueryDTO dto) {
		return BeanUtil.convertBean(this.getById(dto.getId()), StuStudentInfoVO.class);
	}

	/**
	 * 查询学生信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 学生信息表VO列表
	 */
	@Override
	public List<StuStudentInfoVO> pageData(StuStudentInfoQueryDTO dto) {
		return BeanUtil.convertPage(this.list(), StuStudentInfoVO.class);
	}
}