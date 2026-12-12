package pe.ffernacu.domain.exception;

public final class SolicitudDuplicadaException extends NegocioException{

    public SolicitudDuplicadaException(String idSolicitud) {
        super("ERR_NEG_SOLICITUD_DUPLICADA", "Ya existe una solicitud registrada con el id: " + idSolicitud);
    }

    public SolicitudDuplicadaException(String idSolicitud, Throwable causa) {
        super("ERR_NEG_SOLICITUD_DUPLICADA", "Concurrencia detectada para el id: " + idSolicitud);
        initCause(causa);
    }
}
