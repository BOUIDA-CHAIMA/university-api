package edu.poytechmonastir.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Point d'entrée de l'API : c'est la classe que l'on lance (bouton Run).
// @SpringBootApplication active l'auto-configuration et scanne ce package
// et ses sous-packages (Controllers, Repository, entities, Config...).
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
