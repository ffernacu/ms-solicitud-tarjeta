package pe.ffernacu.infrastructure.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public record AgenciaStockIdEntity(
        @Column(name = "codigo_agencia", nullable = false)
        String codigoAgencia,

        @Column(name = "codigo_producto", nullable = false)
        String codigoProducto
) implements Serializable {}
