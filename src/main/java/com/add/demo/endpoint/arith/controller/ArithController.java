package com.add.demo.endpoint.arith.controller;

import com.add.demo.endpoint.arith.service.ArithService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/arith")
public class ArithController {
    private ArithService arithService;

    public ArithController(ArithService arithService) {
        this.arithService = arithService;
    }

    @GetMapping("/add")
    public int add(int a, int b) {
        return arithService.add(a, b);
    }

    @GetMapping("/subtract")
    public int subtract(int a, int b) {
        return arithService.subtract(a, b);
    }

    @GetMapping("/multiply")
    public int multiply(int a, int b) {
        return arithService.multiply(a, b);
    }

    @GetMapping("/divide")
    public int divide(int a, int b) {
        return arithService.divide(a, b);
    }
}
