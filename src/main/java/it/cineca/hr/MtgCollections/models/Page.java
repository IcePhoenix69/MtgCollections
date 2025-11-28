package it.cineca.hr.MtgCollections.models;

import lombok.Data;

import java.util.List;

@Data
public class Page<T> {
   private int page;
   private int pageSize;
   private List<T> data;
   private long totalElements;

   public Page(List<T> data, int page, int pageSize, long totalElements) {
      this.data = data;
      this.page = page;
      this.pageSize = pageSize;
      this.totalElements = totalElements;
   }
}

