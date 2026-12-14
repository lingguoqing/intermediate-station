package com.ling.intermediategateway;

import com.alicp.jetcache.anno.config.EnableCreateCacheAnnotation;
import com.alicp.jetcache.anno.config.EnableMethodCache;
import com.ling.intermediatecore.IntermediateCoreApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan(basePackages = {"com.ling.intermediategateway.mapper"})
@EnableMethodCache(basePackages = "com.ling.intermediateai", order = -9999)
@EnableCreateCacheAnnotation
@EnableDiscoveryClient
@ComponentScan(basePackageClasses = {IntermediateCoreApplication.class, IntermediateGatewayApplication.class})
public class IntermediateGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(IntermediateGatewayApplication.class, args);
    }

}
