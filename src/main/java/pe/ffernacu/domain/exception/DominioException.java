package pe.ffernacu.domain.exception;

public abstract sealed class DominioException extends RuntimeException
        permits NegocioException, InfraestructuraException {

    private final String codigoError;

    protected DominioException(String codigoError, String mensaje) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    protected DominioException(String codigoError, String mensaje, Throwable causa) {
        super(mensaje, causa);
        this.codigoError = codigoError;
    }

    public String getCodigoError() {
        return codigoError;
    }
}