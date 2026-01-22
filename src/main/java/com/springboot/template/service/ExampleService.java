package com.springboot.template.service;

import com.springboot.template.controller.dto.ExampleRequest;
import com.springboot.template.controller.dto.ExampleResponse;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ExampleService {

  private static final Logger log = LoggerFactory.getLogger(ExampleService.class);

  public ExampleResponse process(ExampleRequest request) {
    String requestId = UUID.randomUUID().toString();
    log.info(
        "Processed example request userId={} value={} requestId={}",
        request.userId(),
        request.value(),
        requestId);
    return new ExampleResponse("SUCCESS", requestId);
  }
}
