package pe.ffernacu.infrastructure.out.persistence.adapter;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.ffernacu.infrastructure.out.persistence.entity.SolicitudTarjetaEntity;

import java.util.Optional;

public interface SolicitudTarjetaRepositoryJPA extends JpaRepository<SolicitudTarjetaEntity, Integer> {
    Optional<SolicitudTarjetaEntity> findOneById(String id);
}
