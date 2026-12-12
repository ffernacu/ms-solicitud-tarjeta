package pe.ffernacu.domain.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Evento {
    private String codigoSaga;
    private String codigoEvento;
    private String tipo;
    private String fechaProceso;
}
