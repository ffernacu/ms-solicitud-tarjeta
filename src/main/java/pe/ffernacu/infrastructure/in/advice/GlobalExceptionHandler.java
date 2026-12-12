package pe.ffernacu.infrastructure.in.advice;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import pe.ffernacu.domain.exception.DominioException;
import pe.ffernacu.domain.exception.InfraestructuraException;
import pe.ffernacu.domain.exception.NegocioException;
import pe.ffernacu.domain.exception.SolicitudDuplicadaException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Maneja TODA tu jerarquía de Dominio (Negocio e Infraestructura) en un solo método
    @ExceptionHandler(DominioException.class)
    public ResponseEntity<ErrorResponse> manejarDominio(DominioException ex) {
        HttpStatus status = switch (ex) {
            case SolicitudDuplicadaException e -> HttpStatus.CONFLICT;
            case NegocioException e            -> HttpStatus.UNPROCESSABLE_ENTITY;
            case InfraestructuraException e    -> HttpStatus.INTERNAL_SERVER_ERROR;
        };

        String mensaje = switch (ex) {
            case NegocioException e         -> {
                log.warn("Error de negocio: {}", e.getMessage());
                yield e.getMessage();
            }
            case InfraestructuraException e -> {
                log.error("Error de infraestructura en {}: {}", e.getComponente(), e.getMessage(), e);
                yield "Ocurrió un error técnico. Intente nuevamente más tarde.";
            }
        };

        return ResponseEntity.status(status).body(new ErrorResponse(mensaje));
    }

    // 2. Maneja errores de validación de entrada (@Valid, @UUID, @RequestHeader)
    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            ConstraintViolationException.class,
            MissingRequestHeaderException.class,
            HandlerMethodValidationException.class
    })
    public ResponseEntity<ErrorResponse> manejarValidaciones(Exception ex) {
        String mensaje = switch (ex) {
            case MethodArgumentNotValidException e -> e.getBindingResult().getFieldErrors().stream()
                    .findFirst()
                    .map(DefaultMessageSourceResolvable::getDefaultMessage)
                    .orElse("Datos de entrada inválidos");
            case ConstraintViolationException e -> e.getConstraintViolations().stream()
                    .findFirst()
                    .map(ConstraintViolation::getMessage)
                    .orElse("Parámetros de entrada inválidos");
            case MissingRequestHeaderException e -> "Falta la cabecera obligatoria: " + e.getHeaderName();
            case HandlerMethodValidationException e -> e.getAllErrors().stream()
                    .findFirst()
                    .map(MessageSourceResolvable::getDefaultMessage)
                    .orElse("Parámetros o cabeceras inválidos");
            default -> "Petición incorrecta";
        };

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(mensaje));
    }

    // 3. Red de seguridad para cualquier excepción no controlada
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejarErrorInesperado(Exception ex) {
        log.error("Error inesperado no controlado: {}", ex.getMessage(), ex);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Error interno del servidor."));
    }
}
