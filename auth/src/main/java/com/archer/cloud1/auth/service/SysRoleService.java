package com.archer.cloud1.auth.service;

import com.archer.cloud1.auth.domain.SysRole;
import com.archer.cloud1.auth.dto.query.SysRoleQueryDTO;
import com.archer.cloud1.auth.dto.save.SysRoleSaveDTO;
import com.archer.cloud1.auth.vo.SysRoleVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 角色信息表
 *
 * @author Archer
 */
public interface SysRoleService extends IService<SysRole> {

	/**
	 * 新增角色信息表
	 *
	 * @param dto 角色信息表数据
	 */
	void insertData(SysRoleSaveDTO dto);

	/**
	 * 更新角色信息表
	 *
	 * @param dto 角色信息表数据
	 */
	void updateData(SysRoleSaveDTO dto);

	/**
	 * 删除角色信息表
	 *
	 * @param dto 角色信息表查询条件
	 */
	void deleteData(SysRoleQueryDTO dto);

	/**
	 * 查询角色信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 角色信息表VO
	 */
	SysRoleVO getData(SysRoleQueryDTO dto);

	/**
	 * 查询角色信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 角色信息表VO列表
	 */
	List<SysRoleVO> pageData(SysRoleQueryDTO dto);
}