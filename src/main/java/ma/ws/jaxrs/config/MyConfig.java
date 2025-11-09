package ma.ws.jaxrs.config;

import ma.ws.jaxrs.controllers.CompteRestJaxRSAPI;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for Jersey (JAX-RS implementation)
 * Registers REST API controllers and configures the Jersey servlet
 */
@Configuration
public class MyConfig {
    /**
     * Creates and configures the Jersey ResourceConfig bean
     * Registers the CompteRestJaxRSAPI controller to handle REST endpoints
     * 
     * @return Configured ResourceConfig with registered REST controllers
     */
    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig jerseyServlet = new ResourceConfig();
        jerseyServlet.register(CompteRestJaxRSAPI.class);
        return jerseyServlet;
    }
}