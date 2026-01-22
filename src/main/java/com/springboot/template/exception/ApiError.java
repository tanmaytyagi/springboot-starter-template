package com.springboot.template.exception;

import java.time.OffsetDateTime;

public record ApiError(String error, String message, String path, String requestId, String timestamp) {
  public static ApiError of(String error, String message, String path, String requestId) {
    return new ApiError(error, message, path, requestId, OffsetDateTime.now().toString());
  }
}
