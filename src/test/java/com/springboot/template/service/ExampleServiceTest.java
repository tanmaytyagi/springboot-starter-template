package com.springboot.template.service;

import static org.junit.jupiter.api.Assertions.*;

import com.springboot.template.controller.dto.ExampleRequest;
import org.junit.jupiter.api.Test;

class ExampleServiceTest {

  private final ExampleService service = new ExampleService();

  @Test
  void process_returnsSuccessAndRequestId() {
    var resp = service.process(new ExampleRequest("123", 42));
    assertEquals("SUCCESS", resp.status());
    assertNotNull(resp.requestId());
    assertFalse(resp.requestId().isBlank());
  }
}
