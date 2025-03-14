package com.gage.customer.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public abstract class CustomerAbstractTest {

  public <T> T convertToObject(String pathJson, Class<T> tclass) throws Exception {

    ObjectMapper mapper = new ObjectMapper();
    mapper.registerModule(new Jdk8Module());
    mapper.registerModule(new JavaTimeModule());
    return mapper.readValue(getJsonFromPath(pathJson), tclass);
  }

  public String generateTokenValid() {
    return Jwts.builder()
            .setSubject("testUser")
            .claim("authorities", List.of("ROLE_USER", "read", "create", "update"))
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
            .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode("34E1MkzXkl0dkZ23IEpk1xnBncCJ4j3IZOrQw82atZPMU96VRXHfnsb2K+SSHEaM")), SignatureAlgorithm.HS256)
            .compact();
  }

  public String generateAccessDenied() {
    return Jwts.builder()
            .setSubject("testUser")
            .claim("authorities", List.of("ROLE_GUEST", "read", "create", "update"))
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
            .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode("34E1MkzXkl0dkZ23IEpk1xnBncCJ4j3IZOrQw82atZPMU96VRXHfnsb2K+SSHEaM")), SignatureAlgorithm.HS256)
            .compact();
  }

  private String getJsonFromPath(String pathJson) throws Exception {

    InputStream inputStream = getClass().getClassLoader().getResourceAsStream(pathJson);

    if (inputStream == null) {
      throw new IllegalArgumentException("No se encontró el archivo JSON en: " + pathJson);
    }

    return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
  }


}
