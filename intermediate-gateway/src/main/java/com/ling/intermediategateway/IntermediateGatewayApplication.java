package com.ling.intermediategateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class IntermediateGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(IntermediateGatewayApplication.class, args);
    }

}
