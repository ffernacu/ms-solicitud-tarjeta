package pe.ffernacu.domain.dto;

import jakarta.validation.constraints.NotBlank;

public record SolicitudTarjetaDTO(
        @NotBlank
        String codigoAgencia,
        @NotBlank
        String codigoProducto,
        @NotBlank
        String codigoCliente
) {}
