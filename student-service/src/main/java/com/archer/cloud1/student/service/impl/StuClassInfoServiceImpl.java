package com.archer.cloud1.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.student.domain.StuClassInfo;
import com.archer.cloud1.student.dto.query.StuClassInfoQueryDTO;
import com.archer.cloud1.student.dto.save.StuClassInfoSaveDTO;
import com.archer.cloud1.student.vo.StuClassInfoVO;
import com.archer.cloud1.student.service.StuClassInfoService;
import com.archer.cloud1.student.mapper.StuClassInfoMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 班级信息表
 *
 * @author Archer
 */
@Service
public class StuClassInfoServiceImpl extends ServiceImpl<StuClassInfoMapper, StuClassInfo> implements StuClassInfoService {

	/**
	 * 新增班级信息表
	 *
	 * @param dto 班级信息表数据
	 */
	@Override
	public void insertData(StuClassInfoSaveDTO dto) {
		this.save(BeanUtil.convertBean(dto, StuClassInfo.class));
	}

	/**
	 * 更新班级信息表
	 *
	 * @param dto 班级信息表数据
	 */
	@Override
	public void updateData(StuClassInfoSaveDTO dto) {
		this.updateById(BeanUtil.convertBean(dto, StuClassInfo.class));
	}

	/**
	 * 删除班级信息表
	 *
	 * @param dto 班级信息表查询条件
	 */
	@Override
	public void deleteData(StuClassInfoQueryDTO dto) {
		this.removeById(dto.getId());
	}

	/**
	 * 查询班级信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 班级信息表VO
	 */
	@Override
	public StuClassInfoVO getData(StuClassInfoQueryDTO dto) {
		return BeanUtil.convertBean(this.getById(dto.getId()), StuClassInfoVO.class);
	}

	/**
	 * 查询班级信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 班级信息表VO列表
	 */
	@Override
	public List<StuClassInfoVO> pageData(StuClassInfoQueryDTO dto) {
		return BeanUtil.convertPage(this.list(), StuClassInfoVO.class);
	}
}