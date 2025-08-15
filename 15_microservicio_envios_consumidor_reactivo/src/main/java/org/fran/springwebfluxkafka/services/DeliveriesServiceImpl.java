package org.fran.springwebfluxkafka.services;

import org.fran.springwebfluxkafka.model.Delivery;
import org.fran.springwebfluxkafka.repository.DeliveriesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

@Service
public class DeliveriesServiceImpl implements DeliveriesService {

    @Autowired
    private DeliveriesRepository deliveriesRepository;

    @Override
    public Flux<Delivery> getPendingDeliveries() {
        return deliveriesRepository.findPendingDeliveries();
    }


    /**
     * Método que escucha el topic de ordenes y crea una entrega
     * @param delivery orden a entregar
     */
    @KafkaListener(topics = "ordersTopic", groupId = "myGroup2")
    public void deliveryManagement(Delivery delivery){
        Delivery newDelivery = new Delivery();
        newDelivery.setProduct(delivery.getProduct());
        newDelivery.setAddress(delivery.getAddress());
        newDelivery.setState("PENDING");
        newDelivery.setDate(LocalDateTime.now());
        deliveriesRepository.save(newDelivery).subscribe();
    }
}
