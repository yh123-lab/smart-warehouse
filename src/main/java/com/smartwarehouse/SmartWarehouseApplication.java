package com.smartwarehouse;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 智慧仓储管理系统启动类
 * 支持 WAR 部署到外置 Tomcat 9（Java EE 8），也可 main 方法独立运行
 */
@SpringBootApplication
@MapperScan("com.smartwarehouse.mapper")
@EnableScheduling
public class SmartWarehouseApplication extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(SmartWarehouseApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(SmartWarehouseApplication.class, args);
        System.out.println("====================================");
        System.out.println("  智慧仓储管理系统启动成功");
        System.out.println("  http://localhost:8080");
        System.out.println("====================================");
    }
}
