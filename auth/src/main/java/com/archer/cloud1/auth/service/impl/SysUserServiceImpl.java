package com.archer.cloud1.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.auth.domain.SysUser;
import com.archer.cloud1.auth.dto.query.SysUserQueryDTO;
import com.archer.cloud1.auth.dto.save.SysUserSaveDTO;
import com.archer.cloud1.auth.vo.SysUserVO;
import com.archer.cloud1.auth.service.SysUserService;
import com.archer.cloud1.auth.mapper.SysUserMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 用户信息表
 *
 * @author Archer
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

	/**
	 * 新增用户信息表
	 *
	 * @param dto 用户信息表数据
	 */
	@Override
	public void insertData(SysUserSaveDTO dto) {
		this.save(BeanUtil.convertBean(dto, SysUser.class));
	}

	/**
	 * 更新用户信息表
	 *
	 * @param dto 用户信息表数据
	 */
	@Override
	public void updateData(SysUserSaveDTO dto) {
		this.updateById(BeanUtil.convertBean(dto, SysUser.class));
	}

	/**
	 * 删除用户信息表
	 *
	 * @param dto 用户信息表查询条件
	 */
	@Override
	public void deleteData(SysUserQueryDTO dto) {
		this.removeById(dto.getId());
	}

	/**
	 * 查询用户信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 用户信息表VO
	 */
	@Override
	public SysUserVO getData(SysUserQueryDTO dto) {
		return BeanUtil.convertBean(this.getById(dto.getId()), SysUserVO.class);
	}

	/**
	 * 查询用户信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 用户信息表VO列表
	 */
	@Override
	public List<SysUserVO> pageData(SysUserQueryDTO dto) {
		return BeanUtil.convertPage(this.list(), SysUserVO.class);
	}
}