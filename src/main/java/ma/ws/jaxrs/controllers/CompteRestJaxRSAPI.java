package ma.ws.jaxrs.controllers;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import ma.ws.jaxrs.entities.Compte;
import ma.ws.jaxrs.repositories.CompteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * REST API Controller for managing bank accounts (Compte)
 * Provides CRUD operations using JAX-RS annotations
 * Supports both JSON and XML response formats
 * Base path: /banque
 */
@Component
@Path("/banque")
public class CompteRestJaxRSAPI {

    @Autowired
    private CompteRepository compteRepository;

    /**
     * GET /banque/comptes
     * Retrieves all bank accounts from the database
     * 
     * @return List of all Compte entities in JSON or XML format
     */
    @Path("/comptes")
    @GET
    @Produces({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    public List<Compte> getComptes() {
        return compteRepository.findAll();
    }

    /**
     * GET /banque/comptes/{id}
     * Retrieves a specific bank account by its ID
     * 
     * @param id The unique identifier of the account
     * @return The Compte entity in JSON or XML format, or null if not found
     */
    @Path("/comptes/{id}")
    @GET
    @Produces({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    public Compte getCompte(@PathParam("id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    /**
     * POST /banque/comptes
     * Creates a new bank account
     * 
     * @param compte The Compte entity to create (from request body in JSON or XML)
     * @return The saved Compte entity with generated ID
     */
    @Path("/comptes")
    @POST
    @Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    @Produces({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    public Compte addCompte(Compte compte) {
        return compteRepository.save(compte);
    }

    /**
     * PUT /banque/comptes/{id}
     * Updates an existing bank account
     * 
     * @param id     The unique identifier of the account to update
     * @param compte The updated Compte data (from request body in JSON or XML)
     * @return The updated Compte entity, or null if not found
     */
    @Path("/comptes/{id}")
    @PUT
    @Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    @Produces({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    public Compte updateCompte(@PathParam("id") Long id, Compte compte) {
        Compte existingCompte = compteRepository.findById(id).orElse(null);
        if (existingCompte != null) {
            // Update the account properties
            existingCompte.setSolde(compte.getSolde());
            existingCompte.setDateCreation(compte.getDateCreation());
            existingCompte.setType(compte.getType());
            return compteRepository.save(existingCompte);
        }
        return null;
    }

    /**
     * DELETE /banque/comptes/{id}
     * Deletes a bank account by its ID
     * 
     * @param id The unique identifier of the account to delete
     */
    @Path("/comptes/{id}")
    @DELETE
    @Produces({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
    public void deleteCompte(@PathParam("id") Long id) {
        compteRepository.deleteById(id);
    }
}