package com.archer.cloud1.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.student.domain.StuSchoolInfo;
import com.archer.cloud1.student.dto.query.StuSchoolInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuSchoolInfoSaveDTO;
import com.archer.cloud1.student.vo.StuSchoolInfoVO;
import com.archer.cloud1.student.service.StuSchoolInfoService;
import com.archer.cloud1.student.mapper.StuSchoolInfoMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 学校信息表
 *
 * @author Archer
 */
@Service
public class StuSchoolInfoServiceImpl extends ServiceImpl<StuSchoolInfoMapper, StuSchoolInfo> implements StuSchoolInfoService {

	/**
	 * 新增学校信息表
	 *
	 * @param dto 学校信息表数据
	 */
	@Override
	public void insertData(StuSchoolInfoSaveDTO dto) {
		this.save(BeanUtil.convertBean(dto, StuSchoolInfo.class));
	}

	/**
	 * 更新学校信息表
	 *
	 * @param dto 学校信息表数据
	 */
	@Override
	public void updateData(StuSchoolInfoSaveDTO dto) {
		this.updateById(BeanUtil.convertBean(dto, StuSchoolInfo.class));
	}

	/**
	 * 删除学校信息表
	 *
	 * @param dto 学校信息表查询条件
	 */
	@Override
	public void deleteData(StuSchoolInfoQueryDTO dto) {
		this.removeById(dto.getId());
	}

	/**
	 * 查询学校信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 学校信息表VO
	 */
	@Override
	public StuSchoolInfoVO getData(StuSchoolInfoQueryDTO dto) {
		return BeanUtil.convertBean(this.getById(dto.getId()), StuSchoolInfoVO.class);
	}

	/**
	 * 查询学校信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 学校信息表VO列表
	 */
	@Override
	public List<StuSchoolInfoVO> pageData(StuSchoolInfoQueryDTO dto) {
		return BeanUtil.convertPage(this.list(), StuSchoolInfoVO.class);
	}
}