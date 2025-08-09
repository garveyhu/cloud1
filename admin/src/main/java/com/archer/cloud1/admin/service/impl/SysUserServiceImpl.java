package com.archer.cloud1.admin.service.impl;

import com.archer.cloud1.common.exception.CustomException;
import com.archer.cloud1.common.utils.UserUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.admin.domain.SysUser;
import com.archer.cloud1.admin.dto.query.SysUserQueryDTO;
import com.archer.cloud1.admin.dto.save.SysUserSaveDTO;
import com.archer.cloud1.admin.vo.SysUserVO;
import com.archer.cloud1.admin.service.SysUserService;
import com.archer.cloud1.admin.mapper.SysUserMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;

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
		Long userId = UserUtil.getUserId();
		if (Objects.isNull(userId)) throw new CustomException("用户信息为空");
		return BeanUtil.convertBean(this.getById(userId), SysUserVO.class);
	}

	/**
	 * 查询用户信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 用户信息表VO列表
	 */
	@Override
	public List<SysUserVO> pageData(SysUserQueryDTO dto) {
		return BeanUtil.convertList(this.list(), SysUserVO.class);
	}
}