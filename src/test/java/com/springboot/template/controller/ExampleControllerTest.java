package com.springboot.template.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

@WebMvcTest(controllers = ExampleController.class)
class ExampleControllerTest {

  @Autowired private MockMvc mvc;

  @Test
  void postExample_requiresAuthByDefault() throws Exception {
    mvc.perform(
            post("/example")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"userId\":\"123\",\"value\":42}"))
        .andExpect(status().isUnauthorized());
  }
}
