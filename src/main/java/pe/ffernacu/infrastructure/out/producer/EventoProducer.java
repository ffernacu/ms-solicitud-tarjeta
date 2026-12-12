package pe.ffernacu.infrastructure.out.producer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import pe.ffernacu.domain.model.Evento;

@Slf4j
@Component
public class EventoProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String solicitudTarjetaTopic;

    public EventoProducer(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topic.producer.solicitud.tarjeta}") String solicitudTarjetaTopic) {
        this.kafkaTemplate = kafkaTemplate;
        this.solicitudTarjetaTopic = solicitudTarjetaTopic;
    }

    public void publicar(Evento evento){
        kafkaTemplate.send(solicitudTarjetaTopic, evento.getCodigoEvento(),evento)
                .whenComplete(this::registrarResultado);;
    }

    private void registrarResultado(SendResult<String, Object> result, Throwable ex) {
        if (ex != null) {
            log.error("Fallo al publicar en [{}]: {}", solicitudTarjetaTopic, ex.getMessage(), ex);
            return;
        }
        var metadata = result.getRecordMetadata();
        log.info("Publicado en [{}] | Partición: {} | Offset: {}",
                solicitudTarjetaTopic, metadata.partition(), metadata.offset());
    }
}
