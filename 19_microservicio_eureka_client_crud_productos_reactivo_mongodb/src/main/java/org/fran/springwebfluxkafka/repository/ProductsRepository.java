package org.fran.springwebfluxkafka.repository;

import org.fran.springwebfluxkafka.model.Product;
import org.springframework.data.mongodb.repository.DeleteQuery;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
public interface ProductsRepository extends ReactiveMongoRepository<Product, Long> {

    Flux<Product> findByCategory(String category);
    Mono<Void> deleteByName(String name);
    @DeleteQuery(value = "{price: {$lt: ?0}}")
    Mono<Void> deleteProductByPrice(BigDecimal price);

}
