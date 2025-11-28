package it.cineca.hr.MtgCollections.controllers;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import it.cineca.hr.MtgCollections.models.Card;
import it.cineca.hr.MtgCollections.models.CreaCardModel;
import it.cineca.hr.MtgCollections.services.CardsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/carte")
public class CardsController {
   @Autowired
   private final CardsService cardsService;

   public CardsController(CardsService cardsService) {
      this.cardsService = cardsService;
   }

   @GetMapping(path = "/allcards", produces = "application/json")
   @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successful operation"), @ApiResponse(responseCode = "400", description = "Invalid request")})
   public List<Card> prendiTutteLeCarte() {
      return cardsService.cercaTutteLeCarte();
   }

   @GetMapping(path = "/card{id}", produces = "application/json")
   @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successful operation"), @ApiResponse(responseCode = "400", description = "Invalid request")})
   public Optional<Card> prendiCartaSpecifica(@PathVariable String id) {
      return cardsService.cercaCartaDaId(id);
   }

   @PostMapping(path = "/crea-card", produces = "application/json")
   @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Successful operation"), @ApiResponse(responseCode = "400", description = "Invalid request")})
   public ResponseEntity<Card> creaCarta(@RequestBody CreaCardModel cardModel) {
      Card nuovaCarta = new Card();
      // setter da aggiungere
      nuovaCarta.setCardName(cardModel.getCardName());
      nuovaCarta.setLang(cardModel.getLang());
      nuovaCarta.setCardVersion(cardModel.getCardVersion());
      nuovaCarta.setCardNumber(cardModel.getCardNumber());
      nuovaCarta.setCardColor(cardModel.getCardColor());
      nuovaCarta.setCardIdentity(cardModel.getCardIdentity());
      nuovaCarta.setManaCost(cardModel.getManaCost());
      nuovaCarta.setCardKeywords(cardModel.getCardKeywords());
      nuovaCarta.setCardType(cardModel.getCardType());
      nuovaCarta.setOracleText(cardModel.getOracleText());
      nuovaCarta.setPower(cardModel.getPower());
      nuovaCarta.setToughness(cardModel.getToughness());
      nuovaCarta.setRarity(cardModel.getRarity());
      nuovaCarta.setLegality(cardModel.getLegality());
      nuovaCarta.setFullArt(cardModel.isFullArt());
      nuovaCarta.setCardImagesUris(cardModel.getCardImagesUris());

      Card cartaNuova = cardsService.salvaNuovaCarta(nuovaCarta);
      return ResponseEntity.status(201).body(nuovaCarta);
   }
}
