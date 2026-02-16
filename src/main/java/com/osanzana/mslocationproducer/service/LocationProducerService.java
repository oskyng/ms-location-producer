package com.osanzana.mslocationproducer.service;

import com.osanzana.mslocationproducer.dto.VehicleLocationDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import static com.osanzana.mslocationproducer.config.RabbitConfig.LOCATION_EXCHANGE;
import static com.osanzana.mslocationproducer.config.RabbitConfig.LOCATION_ROUTING_KEY;

@Slf4j
@Service
public class LocationProducerService {
    private final RabbitTemplate rabbitTemplate;

    public LocationProducerService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(VehicleLocationDTO dto) {
        log.info("Enviando ubicación de vehículo a RabbitMQ: {}", dto.toString());
        rabbitTemplate.convertAndSend(
                LOCATION_EXCHANGE,
                LOCATION_ROUTING_KEY,
                dto
        );
        log.info("Ubicación enviada exitosamente.");
    }
}
