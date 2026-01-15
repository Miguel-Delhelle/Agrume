package dev.mb_labs.agrume.domain.service.example;

import org.springframework.stereotype.Service;

/**
 * Service implementation.
 * This is a Spring-managed bean, needed annotation.
 */
@Service
public class MyServiceImpl implements MyService {

    @Override
    public int method1(int a, int b) {
        return a + b;
    }

    @Override
    public boolean method2(int a, int b) {
        return a >= b;
    }

    @Override
    public String method3(int a, boolean condition) {
        if (condition) {
            return "value: " + a;
        }
        return "condition: false";
    }
}
