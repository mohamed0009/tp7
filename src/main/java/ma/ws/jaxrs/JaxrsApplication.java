package ma.ws.jaxrs;

import ma.ws.jaxrs.entities.Compte;
import ma.ws.jaxrs.entities.TypeCompte;
import ma.ws.jaxrs.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

/**
 * Main Spring Boot application for JAX-RS REST API
 * This class initializes the application and populates the database with sample
 * data
 */
@SpringBootApplication
public class JaxrsApplication {

    public static void main(String[] args) {
        SpringApplication.run(JaxrsApplication.class, args);
    }

    /**
     * CommandLineRunner bean to initialize the database with sample accounts
     * Runs automatically after the application context is loaded
     * 
     * @param compteRepository Repository for managing Compte entities
     * @return CommandLineRunner that creates and displays sample accounts
     */
    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            // Create and save sample accounts
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));

            // Display all created accounts in the console
            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }
}