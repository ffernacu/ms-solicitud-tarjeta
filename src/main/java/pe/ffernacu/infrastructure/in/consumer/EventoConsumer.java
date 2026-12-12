package pe.ffernacu.infrastructure.in.consumer;

import org.springframework.kafka.annotation.KafkaListener;

public class EventoConsumer {

    @KafkaListener(
            topics = "${app.kafka.topic.consumer.tarjeta.activada}",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onTarjetaActivada(){

    }

    @KafkaListener(
            topics = "${app.kafka.topic.consumer.tarjeta.fallida}",
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onTarjetaFallida(){}
}
