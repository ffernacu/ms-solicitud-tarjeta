package pe.ffernacu.domain.model;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class StockAgencia {
    private String codigoAgencia;
    private String codigoProducto;
    private Integer cantidadDisponible;
    private Integer cantidadReservada;
}
