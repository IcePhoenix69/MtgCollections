package it.cineca.hr.MtgCollections.models;

import lombok.Data;

import java.util.List;

@Data
public class CreaUtenteModel {
   private String firstName;
   private String lastName;
   private List<String> colors;
   private List<String> likedCards;
}
