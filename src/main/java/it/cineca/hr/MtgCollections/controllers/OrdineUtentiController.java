package it.cineca.hr.MtgCollections.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import it.cineca.hr.MtgCollections.models.Page;
import it.cineca.hr.MtgCollections.services.UtentiService;
import it.cineca.hr.MtgCollections.models.Utente;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Chiamate da sorting")
@RestController
@RequestMapping("/api/sorting")
public class OrdineUtentiController {
   private final UtentiService utentiService;

   public OrdineUtentiController(UtentiService utentiService) {
      this.utentiService = utentiService;
   }

   @GetMapping(path = "/by-nome-crescente")
   @Operation(summary = "Ordina gli utenti in ordine alfabetico crescente per nome",
           description = "Restituisce la lista di utenti ordinati in modo crescente in base al nome.")
   @ApiResponses(value = {
           @ApiResponse(responseCode = "200", description = "Lista utenti restituita con successo"),
           @ApiResponse(responseCode = "400", description = "Richiesta non valida")
   })
   public List<Utente> ordinePerNomeCrescente() {
      return utentiService.ordinatiPerNomeCrescente();
   }

   @GetMapping(path = "/by-nome-decrescente")
   @Operation(summary = "Ordina gli utenti in ordine alfabetico decrescente per nome",
           description = "Restituisce la lista di utenti ordinati in modo decrescente in base al nome.")
   @ApiResponses(value = {
           @ApiResponse(responseCode = "200", description = "Lista utenti restituita con successo"),
           @ApiResponse(responseCode = "400", description = "Richiesta non valida")
   })
   public List<Utente> ordinePerNomeDecrescente() {
      return utentiService.ordinatiPerNomeDecrescente();
   }

   @GetMapping(path = "/by-id-crescente")
   @Operation(summary = "Ordina gli utenti in ordine crescente di ID",
           description = "Restituisce gli utenti ordinati dal più vecchio al più recente in base all'ID.")
   @ApiResponses(value = {
           @ApiResponse(responseCode = "200", description = "Lista utenti restituita con successo"),
           @ApiResponse(responseCode = "400", description = "Richiesta non valida")
   })
   public List<Utente> ordinePerIdCrescente() {
      return utentiService.ordinatiPerIdCrescente();
   }

   @GetMapping(path = "/by-id-decrescente")
   @Operation(summary = "Ordina gli utenti in ordine decrescente di ID",
           description = "Restituisce gli utenti in ordine inverso rispetto alla creazione, dal più recente al più vecchio.")
   @ApiResponses(value = {
           @ApiResponse(responseCode = "200", description = "Lista utenti restituita con successo"),
           @ApiResponse(responseCode = "400", description = "Richiesta non valida")
   })
   public List<Utente> ordinePerIdDecrescente() {
      return utentiService.ordinatiPerIdDecrescente();
   }

   @GetMapping(path="/utenti-paginati", produces = "application/json")
   @Operation(summary = "Visualizza utenti paginati", description = "Visualizza una pagina di utenti con dimensione e numero pagina specificati")
   public ResponseEntity<Page<Utente>> prendiUtentiPaginati(
           @RequestParam(defaultValue = "0") @Parameter(description = "Numero pagina, zero based") int page,
           @RequestParam(defaultValue = "10") @Parameter(description = "Numero di elementi paginati") int size){
      Pageable pageable = PageRequest.of(page, size);
      Page<Utente> utentiPaginati = utentiService.cercaUtentiPaginati(pageable);
      return ResponseEntity.ok(utentiPaginati);
   }
}
