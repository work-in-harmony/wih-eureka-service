package com.elu.wiheurekads;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class WihEurekaDsApplication {

    public static void main(String[] args) {
        SpringApplication.run(WihEurekaDsApplication.class, args);
    }

}
