package com.springboot.template.controller;

import com.springboot.template.controller.dto.HealthResponse;
import java.time.OffsetDateTime;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

  private final String serviceName;

  public HealthController(@Value("${spring.application.name}") String serviceName) {
    this.serviceName = serviceName;
  }

  @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
  public HealthResponse health() {
    return new HealthResponse("UP", serviceName, OffsetDateTime.now().toString());
  }
}
