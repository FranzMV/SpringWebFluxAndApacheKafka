package org.fran.springwebfluxkafka.controllers;



import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;
import java.time.*;
@RestController
public class NamesController {


    @RequestMapping(value = "/names", method = RequestMethod.GET)
    public Flux<String> getNames() {
        List<String> names = List.of("John", "Jane", "Doe", "Smith");
        return Flux.fromIterable(names)
                .delayElements(Duration.ofSeconds(1));
    }

}
