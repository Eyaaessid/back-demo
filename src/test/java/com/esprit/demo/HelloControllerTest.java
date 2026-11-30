package com.esprit.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HelloControllerTest {

    private final HelloController controller = new HelloController(new CalculatorService());

    @Test
    void helloReturnsTheGreeting() {
        assertEquals("Hello from the back end", controller.hello());
    }

    @Test
    void addDelegatesToTheService() {
        assertEquals(7, controller.add(3, 4));
    }
}
