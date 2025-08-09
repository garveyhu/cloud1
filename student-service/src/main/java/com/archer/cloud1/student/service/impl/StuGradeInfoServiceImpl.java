package com.archer.cloud1.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.student.domain.StuGradeInfo;
import com.archer.cloud1.student.dto.query.StuGradeInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuGradeInfoSaveDTO;
import com.archer.cloud1.student.vo.StuGradeInfoVO;
import com.archer.cloud1.student.service.StuGradeInfoService;
import com.archer.cloud1.student.mapper.StuGradeInfoMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 年级信息表
 *
 * @author Archer
 */
@Service
public class StuGradeInfoServiceImpl extends ServiceImpl<StuGradeInfoMapper, StuGradeInfo> implements StuGradeInfoService {

	/**
	 * 新增年级信息表
	 *
	 * @param dto 年级信息表数据
	 */
	@Override
	public void insertData(StuGradeInfoSaveDTO dto) {
		this.save(BeanUtil.convertBean(dto, StuGradeInfo.class));
	}

	/**
	 * 更新年级信息表
	 *
	 * @param dto 年级信息表数据
	 */
	@Override
	public void updateData(StuGradeInfoSaveDTO dto) {
		this.updateById(BeanUtil.convertBean(dto, StuGradeInfo.class));
	}

	/**
	 * 删除年级信息表
	 *
	 * @param dto 年级信息表查询条件
	 */
	@Override
	public void deleteData(StuGradeInfoQueryDTO dto) {
		this.removeById(dto.getId());
	}

	/**
	 * 查询年级信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 年级信息表VO
	 */
	@Override
	public StuGradeInfoVO getData(StuGradeInfoQueryDTO dto) {
		return BeanUtil.convertBean(this.getById(dto.getId()), StuGradeInfoVO.class);
	}

	/**
	 * 查询年级信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 年级信息表VO列表
	 */
	@Override
	public List<StuGradeInfoVO> pageData(StuGradeInfoQueryDTO dto) {
		return BeanUtil.convertPage(this.list(), StuGradeInfoVO.class);
	}
}