package it.cineca.hr.MtgCollections.models;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "Utenti")
public class Utente {

   @Id
   private String id;

   private String firstName;
   private String lastName;
   private List<String> colors;
   private List<String> likedCards;
}
