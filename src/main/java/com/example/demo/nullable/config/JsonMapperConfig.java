package com.example.demo.nullable.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import org.openapitools.jackson.nullable.JsonNullableModule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JsonMapperConfig {

    @Autowired
    void configureObjectMapper(final ObjectMapper mapper) {
      mapper.registerModule(new JsonNullableModule());
      mapper.registerModule(new Jdk8Module());
    }
}
