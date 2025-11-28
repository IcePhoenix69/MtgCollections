package it.cineca.hr.MtgCollections.services;

import it.cineca.hr.MtgCollections.models.Card;
import it.cineca.hr.MtgCollections.repositories.CardsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CardsService {
   @Autowired
   private final CardsRepository cardsRepository;
   public CardsService(CardsRepository cardsRepository) {
      this.cardsRepository = cardsRepository;
   }
   public List<Card> cercaTutteLeCarte(){
      return cardsRepository.findAll();
   }
   public Optional<Card> cercaCartaDaId(String id){
      return cardsRepository.findById(id);
   }
   public Card salvaNuovaCarta(Card card){
      return cardsRepository.save(card);
   }
}
