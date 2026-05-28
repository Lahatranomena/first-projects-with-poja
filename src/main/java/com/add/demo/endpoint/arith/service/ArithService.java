package com.add.demo.endpoint.arith.service;

import org.springframework.stereotype.Service;

@Service
public class ArithService {
    public boolean validate(Integer a, Integer b) {
        if (a == null || b == null) {
            return false;
        } else if (a < 0 || b < 0) {
            return false;
        }
        return true;
    }

    public int add(Integer a, Integer b) {
        if (validate(a, b) == true) {
            return a + b;
        }
        throw new IllegalArgumentException("a and b must positive");
    }

    public int subtract(Integer a, Integer b) {
        if (validate(a, b) == true) {
            return a - b;
        }
        throw new IllegalArgumentException("a and b must positive");
    }

    public int multiply(Integer a, Integer b) {
        if (validate(a, b) == true) {
            return a * b;
        }
        throw new IllegalArgumentException("a and b must positive");
    }

    public int divide(Integer a, Integer b) {
        if (validate(a, b) == true) {
            return a / b;
        }
        throw new IllegalArgumentException("a and b must positive");
    }
}
