package pe.ffernacu.infrastructure.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table(schema = "inventario", name = "stock")
@Entity(name = "AgenciaStock")
public class AgenciaStockEntity {

    @EmbeddedId
    private AgenciaStockIdEntity id;

    @Column(name = "cantidad_disponible", nullable = false)
    private Integer cantidadDisponible;

    @Column(name = "cantidad_reservada", nullable = false)
    private Integer cantidadReservada;
}
