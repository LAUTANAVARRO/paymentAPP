package com.example.indexspringbootproyect;

import org.springframework.boot.SpringApplication;

public class TestIndexSpringBootProyectApplication {

    public static void main(String[] args) {
        SpringApplication.from(IndexSpringBootProyectApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
