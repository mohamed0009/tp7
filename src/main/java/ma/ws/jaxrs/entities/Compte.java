package ma.ws.jaxrs.entities;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.ws.jaxrs.entities.TypeCompte;

import java.util.Date;

/**
 * Entity class representing a bank account (Compte)
 * This class is mapped to a database table and supports XML serialization
 * Uses Lombok annotations to reduce boilerplate code
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double solde; // Account balance

    @Temporal(TemporalType.DATE)
    private Date dateCreation; // Account creation date

    @Enumerated(EnumType.ORDINAL)
    private TypeCompte type; // Account type (COURANT or EPARGNE)
}