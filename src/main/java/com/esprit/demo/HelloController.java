package com.esprit.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final CalculatorService calculator;

    public HelloController(CalculatorService calculator) {
        this.calculator = calculator;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from the back end";
    }

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return calculator.add(a, b);
    }
}
