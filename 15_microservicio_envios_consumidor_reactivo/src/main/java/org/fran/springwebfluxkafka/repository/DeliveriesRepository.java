package org.fran.springwebfluxkafka.repository;

import org.fran.springwebfluxkafka.model.Delivery;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface DeliveriesRepository extends ReactiveCrudRepository<Delivery, Long> {

    @Query("SELECT * FROM deliveries WHERE state = 'PENDING'")
    Flux<Delivery> findPendingDeliveries();
}
