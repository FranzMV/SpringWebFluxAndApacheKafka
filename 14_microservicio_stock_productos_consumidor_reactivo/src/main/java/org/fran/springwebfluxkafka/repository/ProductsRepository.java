package org.fran.springwebfluxkafka.repository;

import org.fran.springwebfluxkafka.model.Product;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;


public interface ProductsRepository extends ReactiveCrudRepository<Product, Long> {

    Flux<Product> findByCategory(String category);

    @Transactional
    @Modifying
    Mono<Void> deleteByName(String name);

    @Transactional
    @Modifying
    @Query("DELETE FROM products WHERE price >?")
    Mono<Void> deleteProductByPrice(BigDecimal price);


}
