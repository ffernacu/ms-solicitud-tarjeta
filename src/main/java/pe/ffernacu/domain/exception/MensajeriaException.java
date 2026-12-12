package pe.ffernacu.domain.exception;

public final class MensajeriaException extends InfraestructuraException {

    public MensajeriaException(String broker, String mensaje, boolean reintentable, Throwable causa) {
        super("ERR_INFRA_MSG", broker, mensaje, reintentable, causa);
    }
}
