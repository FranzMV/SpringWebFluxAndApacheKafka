package org.fran.springwebfluxkafka.controllers;

import org.fran.springwebfluxkafka.model.Order;
import org.fran.springwebfluxkafka.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {


    @Autowired
    private OrderService orderService;

    @PostMapping(value = "/new-order", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> newOrder(@RequestBody Order order) {
        try {
            orderService.registerOrder(order);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
