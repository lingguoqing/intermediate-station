package com.ling.intermediateadmin;

import com.alicp.jetcache.anno.config.EnableCreateCacheAnnotation;
import com.alicp.jetcache.anno.config.EnableMethodCache;
import com.ling.intermediatecore.IntermediateCoreApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
@MapperScan(basePackages = {"com.ling.intermediateadmin.mapper"})
@EnableMethodCache(basePackages = "com.ling.intermediateai", order = -9999)
@EnableCreateCacheAnnotation
@EnableDiscoveryClient
@ComponentScan(basePackageClasses = {IntermediateCoreApplication.class, IntermediateAdminApplication.class})
public class IntermediateAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(IntermediateAdminApplication.class, args);
    }

}
