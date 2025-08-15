package org.fran.springwebfluxkafka.runners;

import org.fran.springwebfluxkafka.model.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

import static org.fran.springwebfluxkafka.constants.Constants.*;

/**
 *  Clase que implementa la interfaz CommandLineRunner para ejecutar código al iniciar la aplicación
 *  y realizar pruebas de los servicios REST del microservicio 03
 */
@Component
public class TestRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {


        //Nos suscribimos a los eventos del microservicio 03
        WebClient client = WebClient.create(URL_BASE_PATH);
        //Realizamos las llamadas al microservicio 03 a través de la ruta /all-products
        //Y obtenemos todos los productos
        Flux<Product> resultAllProducts = client.get()
                .uri(ALL_PRODUCTS_PATH)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToFlux(Product.class);

        System.out.println("Todos los productos: ");
        resultAllProducts.subscribe(System.out::println);



        //2- Suscribirse para dar de alta un producto
        client.post()
            .uri(SAVE_PRODUCT_PATH)
            .accept(MediaType.APPLICATION_JSON)
            .body
            (
                Mono.just
                (
                    new Product
                    (
                        108L,
                        "ProductoTest",
                        new BigDecimal("100.00"),
                        "CategoriaTest",
                        10L
                    )
                ), Product.class
            )
            .retrieve()
            .bodyToMono(Void.class)
            .doOnTerminate(() -> System.out.println("Producto dado de alta o no"))
            .block();//Bloqueamos la ejecución del hilo para que se ejecute de manera sincrónica y haya emitido su valor final




        //3- Suscribirse para buscar un producto por id
        final int idToFind = 102;
        Mono<Product> resultById = client.get()
            .uri(BY_PRODUCT_ID_PATH +idToFind)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToMono(Product.class);

        System.out.println("Producto por id: ");
        resultById.subscribe(System.out::println);
        resultById.switchIfEmpty(Mono.just(new Product()).map(p->
        {
            System.out.println("No se ha encontrado producto");
            return p;
        })).block();



        //4- Suscribirse para buscar un producto por categoria
        final String category = "Limpieza";
        Flux<Product> resultByCategory = client.get()
            .uri(BY_CATEGORY_PATH + category)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .bodyToFlux(Product.class);

        System.out.println("Productos por categoría");
        resultByCategory.subscribe(System.out::println);



        //5- Suscribirse para eliminar un producto
        final int idToDelete = 108;
        client.delete()
            .uri(DELETE_PRODUCT_PATH + idToDelete)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            //Si no encontramos el producto a eliminar, capturamos el NOT_FOUND y mostramos un mensaje
            .onStatus(HttpStatusCode::is4xxClientError,
                clientResponse ->
                {
                    System.out.println("Producto no encontrado");
                    return Mono.empty();
                }
            )
            .bodyToMono(Product.class)
            .subscribe(product -> System.out.println("Producto eliminado: " + product));




        //6- Suscribirse para actualizar un producto
        final int idToUpdate = 104;
        final String newPrice = "700.00";

        client.put()
            .uri(UPDATE_PRODUCT_PATH+ idToUpdate + "&price=" + newPrice)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            //Si no encontramos el producto a eliminar, capturamos el NOT_FOUND y mostramos un mensaje
            .onStatus(HttpStatusCode::is4xxClientError,
                clientResponse ->
                {
                    System.out.println("Producto no encontrado");
                    return Mono.empty();
                }
            )
            .bodyToMono(Product.class)
            .subscribe(product -> System.out.println("Producto actualizado: " + product));
    }
}
