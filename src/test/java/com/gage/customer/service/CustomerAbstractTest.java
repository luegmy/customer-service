package com.gage.customer.service;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public abstract class CustomerAbstractTest {

  public <T> T convertToObject(String pathJson, Class<T> tclass) throws Exception {

    ObjectMapper mapper = new ObjectMapper();
    mapper.registerModule(new Jdk8Module());
    mapper.registerModule(new JavaTimeModule());
    return mapper.readValue(getJsonFromPath(pathJson), tclass);
  }

  public String generateTokenValid() {
    return JWT.create()
            .withIssuer("authUser")
            .withSubject("testUser")
            .withClaim("authorities", List.of("ADMIN"))
            .withIssuedAt(new Date())
            .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
            .withJWTId(UUID.randomUUID().toString())
            .withNotBefore(new Date(System.currentTimeMillis()))
            .sign(Algorithm.HMAC256("mysecret"));
  }

  private String getJsonFromPath(String pathJson) throws Exception {

    InputStream inputStream = getClass().getClassLoader().getResourceAsStream(pathJson);

    if (inputStream == null) {
      throw new IllegalArgumentException("No se encontró el archivo JSON en: " + pathJson);
    }

    return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
  }


}
