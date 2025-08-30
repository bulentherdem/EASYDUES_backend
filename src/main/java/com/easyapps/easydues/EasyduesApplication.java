package com.easyapps.easydues;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableScheduling
public class EasyduesApplication {

    public static void main(String[] args) {
        SpringApplication.run(EasyduesApplication.class, args);
    }

}
