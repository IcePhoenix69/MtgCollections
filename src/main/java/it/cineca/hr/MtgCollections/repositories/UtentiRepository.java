package it.cineca.hr.MtgCollections.repositories;

import it.cineca.hr.MtgCollections.models.Utente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UtentiRepository extends MongoRepository<Utente, String> {
}
