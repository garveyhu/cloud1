package com.archer.cloud1.auth.service;

import com.archer.cloud1.auth.domain.SysUserRole;
import com.archer.cloud1.auth.dto.query.SysUserRoleQueryDTO;
import com.archer.cloud1.auth.dto.save.SysUserRoleSaveDTO;
import com.archer.cloud1.auth.vo.SysUserRoleVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 用户和角色关联表
 *
 * @author Archer
 */
public interface SysUserRoleService extends IService<SysUserRole> {

	/**
	 * 新增用户和角色关联表
	 *
	 * @param dto 用户和角色关联表数据
	 */
	void insertData(SysUserRoleSaveDTO dto);

	/**
	 * 更新用户和角色关联表
	 *
	 * @param dto 用户和角色关联表数据
	 */
	void updateData(SysUserRoleSaveDTO dto);

	/**
	 * 删除用户和角色关联表
	 *
	 * @param dto 用户和角色关联表查询条件
	 */
	void deleteData(SysUserRoleQueryDTO dto);

	/**
	 * 查询用户和角色关联表（id）
	 *
	 * @param dto 查询条件
	 * @return 用户和角色关联表VO
	 */
	SysUserRoleVO getData(SysUserRoleQueryDTO dto);

	/**
	 * 查询用户和角色关联表（分页）
	 *
	 * @param dto 查询条件
	 * @return 用户和角色关联表VO列表
	 */
	List<SysUserRoleVO> pageData(SysUserRoleQueryDTO dto);
}