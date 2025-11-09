package ma.ws.jaxrs.repositories;

import ma.ws.jaxrs.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for managing Compte (bank account) entities
 * Extends JpaRepository to provide CRUD operations and query methods
 * Spring Data JPA automatically implements this interface at runtime
 */
public interface CompteRepository extends JpaRepository<Compte, Long> {
}