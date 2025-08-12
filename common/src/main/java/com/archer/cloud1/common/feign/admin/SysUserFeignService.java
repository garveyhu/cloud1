package com.archer.cloud1.common.feign.admin;

import com.archer.cloud1.common.feign.admin.dto.query.SysUserQueryDTO;
import com.archer.cloud1.common.feign.admin.dto.save.SysUserSaveDTO;
import com.archer.cloud1.common.vo.ResultVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 系统用户服务
 *
 * @author Archer
 */
@FeignClient(name = "admin", path = "/sysUser")
public interface SysUserFeignService {

    @PostMapping("/insert")
    ResultVO<?> insert(@RequestBody SysUserSaveDTO dto);

    @PostMapping("/update")
    ResultVO<?> update(@RequestBody SysUserSaveDTO dto);

    @PostMapping("/delete")
    ResultVO<?> delete(@RequestBody SysUserQueryDTO dto);

    @PostMapping("/get")
    ResultVO<?> get(@RequestBody SysUserQueryDTO dto);

    @PostMapping("/page")
    ResultVO<?> page(@RequestBody SysUserQueryDTO dto);
}
