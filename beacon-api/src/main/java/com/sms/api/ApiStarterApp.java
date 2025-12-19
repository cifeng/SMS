package com.sms.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 启动类
 * 
 * @author: cifeng
 * @date: 2025-12-19 11:30
 * @version V1.0
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ApiStarterApp {

    public static void main(String[] args) {
        SpringApplication.run(ApiStarterApp.class,args);
    }

}
