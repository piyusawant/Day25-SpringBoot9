package com.example.springdatajpaimple;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class SpringDataJpaImpleApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringDataJpaImpleApplication.class, args);
    }

}
