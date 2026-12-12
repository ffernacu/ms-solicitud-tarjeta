package pe.ffernacu.infrastructure.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;
import pe.ffernacu.domain.exception.PersistenciaException;
import pe.ffernacu.domain.exception.SolicitudDuplicadaException;
import pe.ffernacu.domain.model.SolicitudTarjeta;
import pe.ffernacu.domain.repository.SolicitudTarjetaRepository;
import pe.ffernacu.infrastructure.out.persistence.entity.SolicitudTarjetaEntity;

import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class SolicitudTarjetaAdapter implements SolicitudTarjetaRepository {

    private final SolicitudTarjetaRepositoryJPA solicitudTarjetaRepositoryJPA;

    @Override
    public void registrar(SolicitudTarjeta solicitudTarjeta) {
        try{
            solicitudTarjetaRepositoryJPA.save(map(solicitudTarjeta));
        }
        catch (DataIntegrityViolationException ex) {
            throw new SolicitudDuplicadaException(solicitudTarjeta.getCodigoSolicitud(), ex);
        } catch (DataAccessException ex) {
            throw new PersistenciaException("Error técnico al registrar la solicitud de tarjeta", ex);
        }
    }

    @Override
    public Optional<SolicitudTarjeta> buscar(String id) {
        return solicitudTarjetaRepositoryJPA.findOneById(id)
                .map(this::map);
    }

    @Override
    public void actualizar(SolicitudTarjeta solicitudTarjeta) {
    }

    private SolicitudTarjetaEntity map(SolicitudTarjeta solicitudTarjeta){
        SolicitudTarjetaEntity entity = new SolicitudTarjetaEntity();
        entity.setId(solicitudTarjeta.getCodigoSolicitud());
        entity.setCodigoAgencia(solicitudTarjeta.getCodigoAgencia());
        entity.setCodigoProducto(solicitudTarjeta.getCodigoProducto());
        entity.setCodigoCliente(solicitudTarjeta.getCodigoCliente());
        entity.setEstado(solicitudTarjeta.getEstado());
        entity.setFechaCreacion(LocalDateTime.now());
        return entity;
    }

    private SolicitudTarjeta map(SolicitudTarjetaEntity entity) {
        if (entity == null) {
            return null;
        }
        SolicitudTarjeta solicitudTarjeta = new SolicitudTarjeta();
        solicitudTarjeta.setCodigoSolicitud(entity.getId());
        solicitudTarjeta.setCodigoAgencia(entity.getCodigoAgencia());
        solicitudTarjeta.setCodigoProducto(entity.getCodigoProducto());
        solicitudTarjeta.setCodigoCliente(entity.getCodigoCliente());
        solicitudTarjeta.setEstado(entity.getEstado());
        return solicitudTarjeta;
    }
}
