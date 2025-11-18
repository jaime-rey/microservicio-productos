package com.curso.inicio._11_microservicio_producto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.curso")
@EnableJpaRepositories(basePackages = "com.curso.dao")
@EntityScan(basePackages = "com.curso.model")
public class Application {

    static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
