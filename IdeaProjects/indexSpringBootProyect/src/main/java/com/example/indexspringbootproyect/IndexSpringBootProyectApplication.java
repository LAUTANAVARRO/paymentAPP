package com.example.indexspringbootproyect;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@SpringBootApplication
@RestController
@RequestMapping("/api")
public class IndexSpringBootProyectApplication {

    public static void main(String[] args) {
        SpringApplication.run(IndexSpringBootProyectApplication.class, args);
    }

    public record Saludo(String mensaje, String proyecto) {}

    @GetMapping("/hola")
    public Saludo hola() {
        return new Saludo("API funcionando", "indexspringbootproyect");
    }
}


