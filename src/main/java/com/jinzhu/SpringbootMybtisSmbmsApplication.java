package com.jinzhu;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

// 排除 Security 自动配置
@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
// 扫描 Mapper 接口所在包（替换为实际的 Mapper 根包）
@MapperScan("com.jinzhu.dao")
public class SpringbootMybtisSmbmsApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringbootMybtisSmbmsApplication.class, args);
    }
}