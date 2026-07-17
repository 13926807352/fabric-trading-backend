package com.jinzhu.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 配置类（确保被Spring扫描，包路径正确）
 */
@Configuration
public class MybatisPlusConfig {

    /**
     * 分页插件配置（适配3.4+版本）
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 配置MySQL分页插件，设置溢出分页处理策略（可选，增强容错）
        PaginationInnerInterceptor paginationInnerInterceptor = new PaginationInnerInterceptor(DbType.MYSQL);
        paginationInnerInterceptor.setOverflow(true); // 页码超出范围时自动查询最后一页
        interceptor.addInnerInterceptor(paginationInnerInterceptor);
        return interceptor;
    }
}