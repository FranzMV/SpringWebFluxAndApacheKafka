package org.fran.springwebfluxkafka.services;

import org.fran.springwebfluxkafka.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class OrderServiceImpl implements OrderService {

    @Value("${kafka.orders.topic}")
    private String topic;

    @Autowired
    private KafkaTemplate<String, Order> kafkaTemplate;


    @Override
    public void registerOrder(Order order) {

        CompletableFuture<SendResult<String, Order>> orderFuture = kafkaTemplate.send(topic, order);
        orderFuture.whenCompleteAsync((result, ex) -> {
            if (ex != null) {
                throw new RuntimeException(ex);
            }
            System.out.println("Order sent successfully: " + result.getProducerRecord().value()
                    +" with offset: " + result.getRecordMetadata().topic());
        });
    }
}
