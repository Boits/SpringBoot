package org.example2.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Как это работает в целом:
 * Когда исключение выбрасывается в каком-либо методе контроллера,
 * Spring ищет подходящий обработчик исключений в следующем порядке:
 * <p>
 * 1) Ищет метод, аннотированный @ExceptionHandler в том же контроллере.
 * 2) Если не находит, то проверяет классы,
 * аннотированные @ControllerAdvice или @RestControllerAdvice.
 * 3) Если находит метод, который соответствует типу выброшенного исключения,
 * он вызывает этот метод и возвращает его результат клиенту.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * @RestControllerAdvice делает класс
     * GlobalExceptionHandler обработчиком исключений для всех REST-контроллеров в приложении.
     */

    /**
     * @ExceptionHandler используется внутри класса,
     * аннотированного @ControllerAdvice или @RestControllerAdvice,
     * чтобы указать, какой метод должен обрабатывать определённые типы исключений.
     * <p>
     * Основные функции @ExceptionHandler:
     * 1) Указывает метод, который должен быть вызван при выбрасывании определённого исключения.
     * 2) Позволяет настроить, какой ответ будет возвращён в случае возникновения ошибки.
     */

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(ResourceNotFoundException ex) {
        log.error("ResourceNotFoundException occurred: {}", ex.getMessage());

        var em = ErrorMessage.builder()
                .message(ex.getMessage())
                .status(HttpStatus.NOT_FOUND)
                .timestamp(LocalDateTime.now().toString())
                .build();

        return ResponseEntity
                .status(em.status())
                .body(em);
    }

    @ExceptionHandler({Exception.class})
    public ResponseEntity<ErrorMessage> handleGeneralException(Exception ex) {
        log.error("Unexpected error occurred: {}", ex.getMessage());

        var em = ErrorMessage.builder()
                .message("Internal Server Error")
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(LocalDateTime.now().toString())
                .build();

        return ResponseEntity
                .status(em.status())
                .body(em);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorMessage> handleValidationExceptions(MethodArgumentNotValidException ex) {
        log.error("Validation error occurred:: {}", ex.getMessage());

        Map<String, String> errors = new HashMap<>();

        BindingResult bindingResult = ex.getBindingResult();
        bindingResult.getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));

        var em = ErrorMessage.builder()
                .message("Validation failed")
                .status(HttpStatus.BAD_REQUEST)
                .details(errors.toString()) // Или можете оставить в виде карты
                .timestamp(LocalDateTime.now().toString())
                .build();

        return ResponseEntity.badRequest().body(em);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErrorMessage> handleAccessDenied(AuthorizationDeniedException ex) {
        log.error("Forbidden error occurred: {}", ex.getMessage());

        var em = ErrorMessage.builder()
                .message("Forbidden error")
                .status(HttpStatus.FORBIDDEN)
                .timestamp(LocalDateTime.now().toString())
                .build();

        return ResponseEntity
                .status(em.status())
                .body(em);
    }
}

