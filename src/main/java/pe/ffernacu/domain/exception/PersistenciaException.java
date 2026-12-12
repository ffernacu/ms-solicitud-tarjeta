package pe.ffernacu.domain.exception;

public final class PersistenciaException extends InfraestructuraException {

    public PersistenciaException(String mensaje, Throwable causa) {
        super("ERR_INFRA_BD", "SQL_SERVER", mensaje, true, causa);
    }
}
