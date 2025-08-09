package com.archer.cloud1.auth.dto.save;

import com.archer.cloud1.auth.domain.SysUserRole;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户和角色关联表
 *
 * @author Archer
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SysUserRoleSaveDTO extends SysUserRole {

}