package pe.ffernacu.domain.dto;

import jakarta.validation.constraints.NotBlank;

public record SolicitudTarjetaDTO(
        @NotBlank(message = "codigoAgencia no debe estar vacio")
        String codigoAgencia,
        @NotBlank(message = "codigoProducto no debe estar vacio")
        String codigoProducto,
        @NotBlank(message = "codigoCliente no debe estar vacio")
        String codigoCliente
) {}
