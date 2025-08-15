package org.fran.springwebfluxkafka.services;

import org.fran.springwebfluxkafka.model.Order;

public interface OrderService {

    void registerOrder(Order order);
}
