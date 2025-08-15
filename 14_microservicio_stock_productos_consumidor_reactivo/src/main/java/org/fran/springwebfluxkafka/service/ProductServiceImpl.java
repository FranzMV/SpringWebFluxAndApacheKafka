package org.fran.springwebfluxkafka.service;


import org.fran.springwebfluxkafka.model.Order;
import org.fran.springwebfluxkafka.model.Product;
import org.fran.springwebfluxkafka.repository.ProductsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Duration;


@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductsRepository productsRepository;


    /**
     * Método que retorna un flujo de productos
     * @return Flux<Product> con los productos
     */
    @Override
    public Flux<Product> getAllProducts() {
        return productsRepository.findAll()
                .delayElements(Duration.ofSeconds(1));//Retrasa la emisión de cada elemento en 1 segundo
    }

    /**
     * Método que retorna un flujo de productos por categoría
     * @param category categoría de los productos
     * @return Flux<Product> con los productos
     */
    @Override
    public Flux<Product> getProductsByCategory(String category) {
        return productsRepository.findByCategory(category);
    }

    /**
     * Método que retorna un producto por su id
     * @param id id del producto
     * @return Mono<Product> con el producto o un Mono vacio si no se encuentra
     */
    @Override
    public Mono<Product> getProductById(Long id) {
        return productsRepository.findById(id);
    }

    /**
     * Método que guarda un nuevo producto
     * @param product producto a guardar
     * @return  Mono<Void> con la operación de guardado
     */
    @Override
    public Mono<Void> saveProduct(Product product) {
        return getProductById(product.getId())
                .switchIfEmpty(Mono.just(product)
                .flatMap(p-> productsRepository.save(p)))
                .then();
    }

    /**
     * Método que elimina un producto por su id
     * @param id id del producto
     * @return Mono<Product> con el producto eliminado
     */
    @Override
    public Mono<Product> deleteProduct(Long id) {
        return getProductById(id)
                .flatMap(p-> productsRepository.deleteById(id)
                .then(Mono.just(p)));

    }

    /**
     * Método que actualiza el precio de un producto
     * @param id id del producto
     * @param price nuevo precio
     * @return Mono<Product> con el producto actualizado
     */
    @Override
    public Mono<Product> updateProduct(Long id, BigDecimal price) {
        return getProductById(id)
                .flatMap(p-> {
                    p.setPrice(price);
                    return productsRepository.save(p);
                });
    }

    /**
     * Método que escucha los mensajes del topic ordersTopic
     * @param order orden recibida
     */
    @KafkaListener(topics = "ordersTopic", groupId = "myGroup1")
    public void manageOrder(Order order){

        //Devuelve un Mono<Product>
        productsRepository.findById(order.getId())
                .flatMap(product-> {
                    product.setStock(product.getStock() - order.getUnits());
                    return productsRepository.save(product);//Devuelve un Mono<Product>
                })//Devuelve un Mono<Product>
                .subscribe();
    }
}
