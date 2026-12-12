package pe.ffernacu.infrastructure.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(schema = "inventario", name = "evento")
public class EventoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    @Column(name = "codigo_saga", nullable = false)
    private String codigoSaga;

    @Column(name = "tipo", nullable = false)
    private String tipo;

    @Column(name = "fechaProceso", nullable = false)
    private String fechaProceso;
}
