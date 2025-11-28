package it.cineca.hr.MtgCollections.configurations;

import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.AbstractJackson2HttpMessageConverter;

@Configuration
public class YamlConfig {
   public static class MappingJackson2YamlHttpMessageConverter extends AbstractJackson2HttpMessageConverter  {
      public MappingJackson2YamlHttpMessageConverter() {
         super(new YAMLMapper().enable(SerializationFeature.INDENT_OUTPUT), MediaType.parseMediaType("application/x-yaml"));
      }
   }
   @Bean
   public HttpMessageConverter<Object> yamlHttpMessageConverter (){
      return new MappingJackson2YamlHttpMessageConverter();
   }
}