package org.fran.springwebfluxkafka.services;

import org.fran.springwebfluxkafka.model.Element;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;

public interface ElementsService {

    Flux<Element> maxPriceElements(BigDecimal maxPrice);
}
