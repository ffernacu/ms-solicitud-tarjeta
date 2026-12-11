package pe.ffernacu.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SolicitudTarjeta {
    private String codigoSolicitud;
    private String codigoAgencia;
    private String codigoProducto;
    private String codigoCliente;
}
