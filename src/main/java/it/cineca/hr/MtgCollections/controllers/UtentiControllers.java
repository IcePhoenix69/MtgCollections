package it.cineca.hr.MtgCollections.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.cineca.hr.MtgCollections.services.UtentiService;
import it.cineca.hr.MtgCollections.models.CreaUtenteModel;
import it.cineca.hr.MtgCollections.models.Utente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Chiamate del'utente", description = "Tutte le chiamate che un utente basilare può fare")
@RestController
@RequestMapping("/api/utenti")
public class UtentiControllers {

   @Autowired
   private final UtentiService utentiService;

   public UtentiControllers(UtentiService utentiService) {
      this.utentiService = utentiService;
   }

   @GetMapping(path = "/allutenti", produces = "application/yaml")
   @Operation(summary = "Visualizza tutti gli utenti", description = "Visualizza tutti gli utenti presenti dentro al database.")
   @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successful operation"), @ApiResponse(responseCode = "400", description = "Invalid request")})
   public List<Utente> prendiTuttuUtenti() {
      return utentiService.cercaTuttiUtenti();
   }

   @GetMapping(path = "/utente/{id}", produces = "application/json")
   @Operation(summary = "Cerca un utente specifico.", description = "Cerca un utente specifico dentro il database tramite un ID specifico.")
   @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successful operation"), @ApiResponse(responseCode = "400", description = "Invalid request")})
   public Optional<Utente> prendiUtenteSpecifico(@PathVariable String id) {
      return utentiService.CercaUtenteSpecifico(id);
   }

   @PostMapping(path = "/creare", produces = "application/json")
   @Operation(summary = "Crea un nuovo utente", description = "Crea un utente con i dati inviati nel body.")
   @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successful operation"), @ApiResponse(responseCode = "400", description = "Invalid request")})
   public ResponseEntity<Utente> creaUtente(@RequestBody CreaUtenteModel utenteDati) {
      Utente nuovoUtente = new Utente();
      nuovoUtente.setFirstName(utenteDati.getFirstName());
      nuovoUtente.setLastName(utenteDati.getLastName());
      nuovoUtente.setColors(utenteDati.getColors());
      nuovoUtente.setLikedCards(utenteDati.getLikedCards());
      Utente utenteNuovo = utentiService.salvaNuovoUtente(nuovoUtente);
      return ResponseEntity.status(201).body(utenteNuovo);
   }

   @PutMapping(path = "/aggiorna-utente/{id}")
   @Operation(summary = "Aggiorna un utente tramite il suo ID", description = "Aggiorna i dati dell'utente tramite i nuovi dati che sono stati inseriti nel body.")
   @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successful operation"), @ApiResponse(responseCode = "400", description = "Invalid request")})
   public ResponseEntity<Utente> aggiornaUtenteDaId(@PathVariable String id, @RequestBody CreaUtenteModel utenteDettagli) {
      Optional<Utente> utenteAggiornato = utentiService.aggiornaUtente(id, utenteDettagli);
      return utenteAggiornato.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
   }

   @DeleteMapping(path = "/cancella-utente/{id}")
   @Operation(summary = "Cancella un utente tramite il suo ID", description = "Cerca un utente tramite il suo ID e viene rimosso dal database")
   public ResponseEntity<Void> eliminaUtente(@PathVariable String id) {
      boolean cancellato = utentiService.eliminaUtente(id);
      if (cancellato) {
         return ResponseEntity.noContent().build();
      } else {
         return ResponseEntity.notFound().build();
      }
   }
}
