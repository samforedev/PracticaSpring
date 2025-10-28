package com.sam.practicaspring;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PracticaSpringApplication {

    public static void main(String[] args) {
        LoadConfiguration();
        SpringApplication.run(PracticaSpringApplication.class, args);
    }

    private static void LoadConfiguration() {
        Dotenv  dotenv = Dotenv.load();
        dotenv.entries().forEach(x -> System.setProperty(x.getKey(), x.getValue()));
    }

}
