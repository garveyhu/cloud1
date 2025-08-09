package com.archer.cloud1.student.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 应用配置
 *
 * @author Archer
 */
@Configuration
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.archer.cloud1.common.feign")
@MapperScan("com.archer.cloud1.**.mapper")
@ComponentScan(basePackages = {"com.archer.cloud1.student", "com.archer.cloud1.common"})
public class ApplicationConfig {
}
