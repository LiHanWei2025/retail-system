package com.xinxuan.retail.retailgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient  //启用服务发现 让网关可以发现其他微服务
public class RetailGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(RetailGatewayApplication.class, args);
    }

}
