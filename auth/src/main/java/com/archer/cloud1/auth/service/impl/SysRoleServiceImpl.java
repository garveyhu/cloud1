package com.archer.cloud1.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.archer.cloud1.auth.domain.SysRole;
import com.archer.cloud1.auth.dto.query.SysRoleQueryDTO;
import com.archer.cloud1.auth.dto.save.SysRoleSaveDTO;
import com.archer.cloud1.auth.vo.SysRoleVO;
import com.archer.cloud1.auth.service.SysRoleService;
import com.archer.cloud1.auth.mapper.SysRoleMapper;
import com.archer.cloud1.common.utils.BeanUtil;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 角色信息表
 *
 * @author Archer
 */
@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {

	/**
	 * 新增角色信息表
	 *
	 * @param dto 角色信息表数据
	 */
	@Override
	public void insertData(SysRoleSaveDTO dto) {
		this.save(BeanUtil.convertBean(dto, SysRole.class));
	}

	/**
	 * 更新角色信息表
	 *
	 * @param dto 角色信息表数据
	 */
	@Override
	public void updateData(SysRoleSaveDTO dto) {
		this.updateById(BeanUtil.convertBean(dto, SysRole.class));
	}

	/**
	 * 删除角色信息表
	 *
	 * @param dto 角色信息表查询条件
	 */
	@Override
	public void deleteData(SysRoleQueryDTO dto) {
		this.removeById(dto.getId());
	}

	/**
	 * 查询角色信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 角色信息表VO
	 */
	@Override
	public SysRoleVO getData(SysRoleQueryDTO dto) {
		return BeanUtil.convertBean(this.getById(dto.getId()), SysRoleVO.class);
	}

	/**
	 * 查询角色信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 角色信息表VO列表
	 */
	@Override
	public List<SysRoleVO> pageData(SysRoleQueryDTO dto) {
		return BeanUtil.convertPage(this.list(), SysRoleVO.class);
	}
}