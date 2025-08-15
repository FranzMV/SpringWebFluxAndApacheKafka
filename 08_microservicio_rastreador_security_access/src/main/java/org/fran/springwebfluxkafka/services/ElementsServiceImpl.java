package org.fran.springwebfluxkafka.services;

import org.fran.springwebfluxkafka.model.Element;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;
import java.util.Base64;

import static org.fran.springwebfluxkafka.constants.Constants.BASE_URL_STORE1_PATH;
import static org.fran.springwebfluxkafka.constants.Constants.BASE_URL_STORE2_PATH;

@Service
public class ElementsServiceImpl implements ElementsService{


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

        WebClient webClient = WebClient.create(url);

        return webClient.get()
                .uri("/all-products")
                .accept(MediaType.APPLICATION_JSON)
                .header("Authorization", "Basic " + getEncoderBase64("user1", "user1"))
                .retrieve()
                .bodyToFlux(Element.class)
                .map(element -> {
                    element.setStoreName(storeName);
                    return element;
                });
    }


    /**
     * This method will return the base64 encoding of the user and password
     * @param user the user
     * @param password the password
     * @return the base64 encoding of the user and password
     */
    private String getEncoderBase64(String user, String password) {
        String userPassword = user + ":" + password;
        return Base64.getEncoder().encodeToString(userPassword.getBytes());
    }
}
