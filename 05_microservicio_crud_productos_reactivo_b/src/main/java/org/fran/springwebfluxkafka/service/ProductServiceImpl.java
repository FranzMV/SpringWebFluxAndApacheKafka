package org.fran.springwebfluxkafka.service;

import org.fran.springwebfluxkafka.data.StaticData;
import org.fran.springwebfluxkafka.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Objects;

@Service
public class ProductServiceImpl implements ProductService{

    @Override
    public Flux<Product> getAllProducts() {
        return Flux.fromIterable(StaticData.getProducts())//Devuelve un FLux de productos
                .delayElements(Duration.ofSeconds(1));//Retrasa la emisión de cada elemento en 1 segundo
    }

    @Override
    public Flux<Product> getProductsByCategory(String category) {
        return Flux.fromIterable(StaticData.getProducts())//Devuelve un FLux de productos, pero esta linea se puede cambiar por la llamada a getAllProducts()
                .filter(product -> product.getCategory().equals(category));
    }

    @Override
    public Mono<Product> getProductById(Long id) {
        return getAllProducts()
                .filter(product -> Objects.equals(product.getId(), id))
                .next();
                //.switchIfEmpty(Mono.error(new RuntimeException("Product not found")));
    }

    @Override
    public Mono<Void> saveProduct(Product product) {
        return getProductById(product.getId())
                .switchIfEmpty(Mono.just(product).map(p-> {
                    StaticData.getProducts().add(p);
                    return p;
                })).then();//Devuelve un Mono<Void> que se completa cuando el Mono<Product> anterior se completa
    }

    @Override
    public Mono<Product> deleteProduct(Long id) {
        return getProductById(id)
                .map(p-> {
                    StaticData.getProducts().removeIf(p1 -> p1.getId().equals(id));
                    return p;
                });
               // .switchIfEmpty(Mono.error(new RuntimeException("Product not found")));
    }

    @Override
    public Mono<Product> updateProduct(Long id, BigDecimal price) {
        return getProductById(id)
                .map(p-> {
                    p.setPrice(price);
                    return p;
                });
    }
}
