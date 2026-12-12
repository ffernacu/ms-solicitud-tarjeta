package pe.ffernacu.application.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.ffernacu.domain.dto.SolicitudTarjetaDTO;
import pe.ffernacu.domain.exception.SolicitudDuplicadaException;
import pe.ffernacu.domain.model.Evento;
import pe.ffernacu.domain.model.SolicitudTarjeta;
import pe.ffernacu.domain.repository.SolicitudTarjetaRepository;
import pe.ffernacu.infrastructure.out.producer.EventoProducer;

import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class SolicitudTarjetaUseCase {

    private final SolicitudTarjetaRepository solicitudTarjetaRepository;
    private final EventoProducer eventoProducer;

    public void procesar(SolicitudTarjetaDTO solicitudTarjetaDTO, String identificador){

        solicitudTarjetaRepository.buscar(identificador)
                .ifPresentOrElse(
                      value -> {throw new SolicitudDuplicadaException(identificador);},
                        () -> solicitudTarjetaRepository.registrar(map(identificador, solicitudTarjetaDTO))
                );
        eventoProducer.publicar(Evento.builder()
                .codigoSaga(identificador)
                .codigoEvento(UUID.randomUUID().toString())
                .build());
        log.info("{}","procesado");
    }

    private SolicitudTarjeta map(String idempotencyKey, SolicitudTarjetaDTO dto) {
        if (dto == null) {
            return null;
        }
        SolicitudTarjeta solicitud = new SolicitudTarjeta();
        solicitud.setCodigoSolicitud(idempotencyKey);
        solicitud.setCodigoAgencia(dto.codigoAgencia());
        solicitud.setCodigoProducto(dto.codigoProducto());
        solicitud.setCodigoCliente(dto.codigoCliente());
        solicitud.setEstado("PENDIENTE");
        return solicitud;
    }

}
