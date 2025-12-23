package com.crud4_3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class Crud43Application {

    public static void main(String[] args) {
        SpringApplication.run(Crud43Application.class, args);
    }

}
