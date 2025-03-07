package com.gage.customer.service;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

public abstract class CustomerAbstractTest {

  public <T> T convertToObject(String pathJson, Class<T> tclass) throws Exception {
    String jsonRequest = getJsonFromPath(pathJson);
    ObjectMapper mapper = new ObjectMapper();
    return mapper.readValue(jsonRequest, tclass);
  }

  private String getJsonFromPath(String pathJson) throws Exception {
    return new String(Files.readAllBytes(Paths.get(Objects.requireNonNull(getClass()
            .getResource(pathJson)).toURI())));
  }
}
