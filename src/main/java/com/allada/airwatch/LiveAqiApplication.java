package com.allada.airwatch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LiveAqiApplication {

    public static void main(String[] args) {

        SpringApplication.run(LiveAqiApplication.class, args);
    }

}
