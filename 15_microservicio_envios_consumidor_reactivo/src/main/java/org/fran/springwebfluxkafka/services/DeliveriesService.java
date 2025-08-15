package org.fran.springwebfluxkafka.services;

import org.fran.springwebfluxkafka.model.Delivery;
import reactor.core.publisher.Flux;

public interface DeliveriesService {

    Flux<Delivery> getPendingDeliveries();
}
