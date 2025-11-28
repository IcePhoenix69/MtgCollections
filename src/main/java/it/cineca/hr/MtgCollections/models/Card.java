package it.cineca.hr.MtgCollections.models;

import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "Cards")
public class Card {

   @Id
   private String id;

   private String cardName;
   private String lang;
   private List<CardVersion> cardVersion;
   private String cardNumber;
   private List<String> cardColor;
   private List<String> cardIdentity;
   private ManaCost manaCost;
   private List<String> cardKeywords;
   private String cardType;
   private String oracleText;
   private String power;
   private String toughness;
   private String rarity;
   private Legality legality;
   private boolean fullArt;
   private CardImagesUris cardImagesUris;

   @Data
   public static class CardVersion {
      private CardEdition cardEdition;
   }

   @Data
   public static class CardEdition {
      private String editionName;
      private String editionAcronym;
      private String editionYear;
      private String releaseDate;
   }

   @Data
   public static class ManaCost {
      private int whiteMana;
      private int blueMana;
      private int blackMana;
      private int greenMana;
      private int redMana;
      private int colorlessMana;
      private int genericMana;
   }

   @Data
   public static class Legality {
      private String standard;
      private String future;
      private String historic;
      private String timeless;
      private String gladiator;
      private String pioneer;
      private String modern;
      private String legacy;
      private String pauper;
      private String vintage;
      private String penny;
      private String commander;
      private String oathbreaker;
      private String standardbrawl;
      private String brawl;
      private String alchemy;
      private String paupercommander;
      private String duel;
      private String oldschool;
      private String premodern;
      private String predh;
   }

   @Data
   public static class CardImagesUris {
      private String small;
      private String normal;
      private String large;
      private String png;
      private String artCrop;
      private String borderCrop;
   }
}
