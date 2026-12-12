package pe.ffernacu.infrastructure.in.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.hibernate.validator.constraints.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.ffernacu.application.usecase.SolicitudTarjetaUseCase;
import pe.ffernacu.domain.dto.SolicitudTarjetaDTO;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/solicitud-tarjeta")
public class SolicitudTarjetaController {

    private final SolicitudTarjetaUseCase solicitudTarjetaUseCase;

    @PostMapping
    public ResponseEntity<String> registrarSolicitudTarjeta(
            @RequestHeader("Idempotency-Key")
            @NotBlank(message = "La cabecera Idempotency-Key es obligatoria")
            @UUID(message = "La cabecera Idempotency-Key debe ser un UUID válido")
            String idempotencyKey,
            @RequestBody @Valid SolicitudTarjetaDTO solicitudTarjetaDTO){
        solicitudTarjetaUseCase.procesar(solicitudTarjetaDTO, idempotencyKey);
        return ResponseEntity.ok("registrado");
    }
}
