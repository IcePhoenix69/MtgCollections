package it.cineca.hr.MtgCollections.repositories;

import it.cineca.hr.MtgCollections.models.Card;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CardsRepository extends MongoRepository<Card, String> {
}
