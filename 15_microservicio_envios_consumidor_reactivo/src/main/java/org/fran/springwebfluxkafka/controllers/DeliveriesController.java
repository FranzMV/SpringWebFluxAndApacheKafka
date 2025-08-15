package org.fran.springwebfluxkafka.controllers;

import org.fran.springwebfluxkafka.model.Delivery;
import org.fran.springwebfluxkafka.services.DeliveriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class DeliveriesController {

    @Autowired
    private DeliveriesService deliveriesService;

    @RequestMapping(value = "/pending-deliveries", method = RequestMethod.GET)
    public ResponseEntity<Flux<Delivery>> getPendingDeliveries(){
        return ResponseEntity.ok().body(deliveriesService.getPendingDeliveries());
    }
}
