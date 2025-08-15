package org.fran.springwebfluxkafka.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class NamesControllerTest {

    @Autowired
    private NamesController namesController;

    @Test
    void getNamesTest() {
        StepVerifier.create(namesController.getNames())
                .expectNext("John")
                .expectNext("Jane")
                .expectNext("Doe")
                .expectNext("Smith")
                .expectNextCount(0)
                .verifyComplete();
    }

    @Test
    void getFirstNameTest() {
        StepVerifier.create(namesController.getNames())
                .expectNext("John")
                .thenCancel()
                .verify();
    }
}