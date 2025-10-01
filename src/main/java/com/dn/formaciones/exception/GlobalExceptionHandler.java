package com.dn.formaciones.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

  // 👉 Método auxiliar para detectar el HttpStatus desde la anotación @ResponseStatus si existe
  private HttpStatus getStatus(Throwable ex) {
    ResponseStatus status = ex.getClass().getAnnotation(ResponseStatus.class);
    if (status != null) {
      return status.value();
    }
    return HttpStatus.INTERNAL_SERVER_ERROR;
  }

  /**
   * Maneja errores tipo BadRequestException (errores de validación propia de la app)
   */
  @ExceptionHandler({
          BadRequestException.class,
          InternalServerErrorException.class
  }
  )
  public ResponseEntity<ExceptionDto> handleBadRequest(RuntimeException ex, HttpServletRequest request) {
      HttpStatus status = getStatus(ex);

    ExceptionDto dto = ExceptionDto.builder()
            .hora(LocalDateTime.now().format(FORMATTER))
            .mensaje(ex.getMessage())
            .url(request.getRequestURI())
            .codeStatus(status.value())
            .build();

    log.error("BadRequestException: {}", ex.getMessage());
    return ResponseEntity.status(status).body(dto);
  }

  /**
   * Maneja errores de validación de @Valid o @Validated en los DTOs (Spring Validation)
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ExceptionDto> handleValidationException(MethodArgumentNotValidException ex,
                                                                HttpServletRequest request) {
    HttpStatus status = HttpStatus.BAD_REQUEST;

    String mensaje = ex.getBindingResult().getAllErrors().stream()
            .map(error -> {
              if (error instanceof org.springframework.validation.FieldError fe) {
                return fe.getField() + ": " + fe.getDefaultMessage();
              } else {
                return error.getDefaultMessage();
              }
            })
            .collect(Collectors.joining(" \n"));

    ExceptionDto dto = ExceptionDto.builder()
            .hora(LocalDateTime.now().format(FORMATTER))
            .mensaje(mensaje)
            .url(request.getRequestURI())
            .codeStatus(status.value())
            .build();

    log.error("ValidationException: {}", mensaje);
    return ResponseEntity.status(status).body(dto);
  }

  /**
   * Maneja cualquier otro RuntimeException que no haya sido capturado antes
   */
  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<ExceptionDto> handleGenericExceptions(RuntimeException ex, HttpServletRequest request) {
    HttpStatus status = getStatus(ex);

    ExceptionDto dto = ExceptionDto.builder()
            .hora(LocalDateTime.now().format(FORMATTER))
            .mensaje(ex.getMessage() != null ? ex.getMessage() : "Error interno del servidor")
            .url(request.getRequestURI())
            .codeStatus(status.value())
            .build();

    log.error("RuntimeException: ", ex);
    return ResponseEntity.status(status).body(dto);
  }
}
