package org.fran.springwebfluxkafka.services;

import org.fran.springwebfluxkafka.model.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;


@Service
public class ElementsServiceImpl implements ElementsService{

    @Autowired
    private WebClient.Builder webClientBuilder;

    private static final String BASE_URL_STORE1_PATH = "http://products1-service";
    private static final String BASE_URL_STORE2_PATH = "http://products2-service";

    @Override
    public Flux<Element> maxPriceElements(BigDecimal maxPrice) {
        //Realizamos la subscripción a los dos flujos de elementos
        //1- Tienda 1 = 03_microservicio_crud_productos_reactivo
        Flux<Element> store1 = catalog(BASE_URL_STORE1_PATH, "store1");
        //2- Tienda 2 = 05_microservicio_crud_productos_reactivo_b
        Flux<Element> store2 = catalog(BASE_URL_STORE2_PATH, "store2");

        //Realizamos la mezcla de los dos flujos y filtramos los elementos que tengan un precio menor o igual al precio máximo
        return Flux.merge(store1, store2)
                .filter(element -> element.getPrice().compareTo(maxPrice) <= 0);
    }


    /**
     * This method will call the catalog service to get all the products
     * @param url the url of the catalog service
     * @param storeName the name of the store
     * @return a flux of elements
     */
    private Flux<Element> catalog(String url, String storeName) {

        WebClient webClient = webClientBuilder.build();
        return webClient.get()
                .uri(url+"/all-products")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToFlux(Element.class)
                .map(element -> {
                    element.setStoreName(storeName);
                    return element;
                });
    }
}
