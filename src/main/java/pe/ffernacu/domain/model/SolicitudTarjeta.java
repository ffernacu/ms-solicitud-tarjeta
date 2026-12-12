package pe.ffernacu.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitudTarjeta {
    private String codigoSolicitud;
    private String codigoAgencia;
    private String codigoProducto;
    private String codigoCliente;
    private String estado;
}
