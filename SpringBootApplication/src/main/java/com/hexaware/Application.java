package com.hexaware;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//annotation
@SpringBootApplication(scanBasePackages = {"com.hexaware"})
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}