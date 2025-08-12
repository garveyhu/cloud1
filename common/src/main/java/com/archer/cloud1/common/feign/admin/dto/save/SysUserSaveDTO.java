package com.archer.cloud1.common.feign.admin.dto.save;

import com.archer.cloud1.common.feign.admin.domain.SysUser;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户信息表
 *
 * @author Archer
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SysUserSaveDTO extends SysUser {

}