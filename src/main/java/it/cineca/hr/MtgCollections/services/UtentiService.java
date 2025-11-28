package it.cineca.hr.MtgCollections.services;

import it.cineca.hr.MtgCollections.models.Page;
import it.cineca.hr.MtgCollections.repositories.UtentiRepository;
import it.cineca.hr.MtgCollections.models.CreaUtenteModel;
import it.cineca.hr.MtgCollections.models.Utente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtentiService {
   @Autowired
   private final UtentiRepository utentiRepository;

   public UtentiService(UtentiRepository utentiRepository) {
      this.utentiRepository = utentiRepository;
   }

   public List<Utente> cercaTuttiUtenti() {
      return utentiRepository.findAll();
   }

   public Optional<Utente> CercaUtenteSpecifico(String id) {
      return utentiRepository.findById(id);
   }

   public Utente salvaNuovoUtente(Utente utente) {
      return utentiRepository.save(utente);
   }

   public Optional<Utente> aggiornaUtente(String id, CreaUtenteModel utenteDettagli) {
      return utentiRepository.findById(id).map(utente1 -> {
         utente1.setFirstName(utenteDettagli.getFirstName());
         utente1.setLastName(utenteDettagli.getLastName());
         utente1.setColors(utenteDettagli.getColors());
         utente1.setLikedCards(utenteDettagli.getLikedCards());
         return utentiRepository.save(utente1);
      });
   }

   public boolean eliminaUtente(String id) {
      if (utentiRepository.existsById(id)) {
         utentiRepository.deleteById(id);
         return true;
      } else {
         return false;
      }
   }

   public List<Utente> ordinatiPerNomeCrescente() {
      return utentiRepository.findAll(Sort.by(Sort.Direction.ASC, "firstName"));
   }

   public List<Utente> ordinatiPerNomeDecrescente() {
      return utentiRepository.findAll(Sort.by(Sort.Direction.DESC, "firstName"));
   }

   public List<Utente> ordinatiPerIdCrescente() {
      return utentiRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
   }

   public List<Utente> ordinatiPerIdDecrescente() {
      return utentiRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
   }

//   public Page<Utente> cercaUtentiPaginati(Pageable pageable){
//      org.springframework.data.domain.Page<Utente> springPage = utentiRepository.findAll(pageable);
//      return new Page<>(
//              springPage.getContent(),
//              springPage.getNumber(),
//              springPage.getSize(),
//              (int) springPage.getTotalElements()
//      );
//   }
   @Autowired
   private MongoTemplate mongoTemplate;

   public Page<Utente> cercaUtentiPaginati(Pageable pageable) {
      Query query = new Query();
      // qui aggiungi criteri se serve, ad esempio:
      // query.addCriteria(Criteria.where("firstName").is("Inti"));

      query.with(pageable); // Applica paginazione

      List<Utente> utenti = mongoTemplate.find(query, Utente.class);

      long total = mongoTemplate.count(Query.of(query).limit(-1).skip(-1), Utente.class);

      return new Page<>(utenti, pageable.getPageNumber(), pageable.getPageSize(), total);
   }
}
