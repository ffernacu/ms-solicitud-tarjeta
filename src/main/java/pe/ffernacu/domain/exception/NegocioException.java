package pe.ffernacu.domain.exception;

public abstract sealed class NegocioException extends DominioException
        permits SolicitudDuplicadaException {

    protected NegocioException(String codigoError, String mensaje) {
        super(codigoError, mensaje);
    }
}
