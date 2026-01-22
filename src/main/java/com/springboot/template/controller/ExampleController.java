package com.springboot.template.controller;

import com.springboot.template.controller.dto.ExampleRequest;
import com.springboot.template.controller.dto.ExampleResponse;
import com.springboot.template.service.ExampleService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExampleController {

  private final ExampleService exampleService;

  public ExampleController(ExampleService exampleService) {
    this.exampleService = exampleService;
  }

  @PostMapping(
      value = "/example",
      consumes = MediaType.APPLICATION_JSON_VALUE,
      produces = MediaType.APPLICATION_JSON_VALUE)
  public ExampleResponse example(@Valid @RequestBody ExampleRequest request) {
    return exampleService.process(request);
  }
}
