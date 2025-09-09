package org.example2.exception;

import lombok.Builder;
import org.springframework.http.HttpStatus;

@Builder
public record ErrorMessage(HttpStatus status,
                           String message,
                           String details,
                           String timestamp) {
}
