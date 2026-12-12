package pe.ffernacu.domain.exception;

public abstract sealed class InfraestructuraException extends DominioException
        permits PersistenciaException, MensajeriaException {

    private final String componente;
    private final boolean reintentable;

    protected InfraestructuraException(
            String codigoError,
            String componente,
            String mensaje,
            boolean reintentable,
            Throwable causa) {
        super(codigoError, mensaje, causa);
        this.componente = componente;
        this.reintentable = reintentable;
    }

    public String getComponente() {
        return componente;
    }

    public boolean isReintentable() {
        return reintentable;
    }
}
