package com.archer.cloud1.student.service.impl;

import com.archer.cloud1.common.feign.admin.SysUserFeignService;
import com.archer.cloud1.common.feign.admin.dto.query.SysUserQueryDTO;
import com.archer.cloud1.common.feign.admin.dto.save.SysUserSaveDTO;
import com.archer.cloud1.common.vo.ResultVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 学生服务-开发者控制器
 *
 * @author Archer
 */
@Service
public class StuDeveloperService {

	@Resource
	private SysUserFeignService sysUserFeignService;

	public ResultVO<?> addUser(SysUserSaveDTO dto) {
		return sysUserFeignService.insert(dto);
	}

	public ResultVO<?> getUser(SysUserQueryDTO dto) {
		return sysUserFeignService.get(dto);
	}
}
