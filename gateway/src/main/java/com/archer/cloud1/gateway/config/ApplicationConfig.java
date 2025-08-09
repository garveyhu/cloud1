package com.archer.cloud1.gateway.config;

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
@ComponentScan(basePackages = {"com.archer.cloud1.gateway", "com.archer.cloud1.common"})
public class ApplicationConfig {
}
