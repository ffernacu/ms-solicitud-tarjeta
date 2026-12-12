package pe.ffernacu.domain.repository;

import pe.ffernacu.domain.model.SolicitudTarjeta;

import java.util.Optional;

public interface SolicitudTarjetaRepository {
    void registrar(SolicitudTarjeta solicitudTarjeta);
    Optional<SolicitudTarjeta> buscar(String id);
    void actualizar(SolicitudTarjeta solicitudTarjeta);
}
