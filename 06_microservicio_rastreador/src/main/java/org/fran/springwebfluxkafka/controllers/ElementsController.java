package org.fran.springwebfluxkafka.controllers;

import org.fran.springwebfluxkafka.model.Element;
import org.fran.springwebfluxkafka.services.ElementsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;

import static org.fran.springwebfluxkafka.constants.Constants.ALL_ELEMENTS_PATH;

@CrossOrigin(origins = "*")
@RestController("/")
public class ElementsController {


    @Autowired
    private ElementsService elementsService;

    @RequestMapping(value = ALL_ELEMENTS_PATH, method = RequestMethod.GET)
    public ResponseEntity<Flux<Element>> getElements(@RequestParam("maxPrice") String maxPrice) {
        return new ResponseEntity<>(elementsService.maxPriceElements(new BigDecimal(maxPrice)), HttpStatus.OK);
    }
}
