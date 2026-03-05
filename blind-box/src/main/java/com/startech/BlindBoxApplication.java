package com.startech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan
@SpringBootApplication
public class BlindBoxApplication {

    public static void main(String[] args) {
        SpringApplication.run(BlindBoxApplication.class, args);
    }

}
