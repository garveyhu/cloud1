package com.archer.cloud1.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.auth.domain.SysUserRole;
import com.archer.cloud1.auth.dto.query.SysUserRoleQueryDTO;
import com.archer.cloud1.auth.dto.save.SysUserRoleSaveDTO;
import com.archer.cloud1.auth.vo.SysUserRoleVO;
import com.archer.cloud1.auth.service.SysUserRoleService;
import com.archer.cloud1.auth.mapper.SysUserRoleMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 用户和角色关联表
 *
 * @author Archer
 */
@Service
public class SysUserRoleServiceImpl extends ServiceImpl<SysUserRoleMapper, SysUserRole> implements SysUserRoleService {

	/**
	 * 新增用户和角色关联表
	 *
	 * @param dto 用户和角色关联表数据
	 */
	@Override
	public void insertData(SysUserRoleSaveDTO dto) {
		this.save(BeanUtil.convertBean(dto, SysUserRole.class));
	}

	/**
	 * 更新用户和角色关联表
	 *
	 * @param dto 用户和角色关联表数据
	 */
	@Override
	public void updateData(SysUserRoleSaveDTO dto) {
		this.updateById(BeanUtil.convertBean(dto, SysUserRole.class));
	}

	/**
	 * 删除用户和角色关联表
	 *
	 * @param dto 用户和角色关联表查询条件
	 */
	@Override
	public void deleteData(SysUserRoleQueryDTO dto) {
		this.removeById(dto.getId());
	}

	/**
	 * 查询用户和角色关联表（id）
	 *
	 * @param dto 查询条件
	 * @return 用户和角色关联表VO
	 */
	@Override
	public SysUserRoleVO getData(SysUserRoleQueryDTO dto) {
		return BeanUtil.convertBean(this.getById(dto.getId()), SysUserRoleVO.class);
	}

	/**
	 * 查询用户和角色关联表（分页）
	 *
	 * @param dto 查询条件
	 * @return 用户和角色关联表VO列表
	 */
	@Override
	public List<SysUserRoleVO> pageData(SysUserRoleQueryDTO dto) {
		return BeanUtil.convertPage(this.list(), SysUserRoleVO.class);
	}
}