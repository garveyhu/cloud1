package com.archer.cloud1.admin.service;

import com.archer.cloud1.admin.domain.SysUser;
import com.archer.cloud1.admin.dto.query.SysUserQueryDTO;
import com.archer.cloud1.admin.dto.save.SysUserSaveDTO;
import com.archer.cloud1.admin.vo.SysUserVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 用户信息表
 *
 * @author Archer
 */
public interface SysUserService extends IService<SysUser> {

	/**
	 * 新增用户信息表
	 *
	 * @param dto 用户信息表数据
	 */
	void insertData(SysUserSaveDTO dto);

	/**
	 * 更新用户信息表
	 *
	 * @param dto 用户信息表数据
	 */
	void updateData(SysUserSaveDTO dto);

	/**
	 * 删除用户信息表
	 *
	 * @param dto 用户信息表查询条件
	 */
	void deleteData(SysUserQueryDTO dto);

	/**
	 * 查询用户信息表（id）
	 *
	 * @param dto 查询条件
	 * @return 用户信息表VO
	 */
	SysUserVO getData(SysUserQueryDTO dto);

	/**
	 * 查询用户信息表（分页）
	 *
	 * @param dto 查询条件
	 * @return 用户信息表VO列表
	 */
	List<SysUserVO> pageData(SysUserQueryDTO dto);
}