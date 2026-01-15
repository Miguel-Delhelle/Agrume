package dev.mb_labs.agrume.domain.service.example;

/**
 * Service contract.
 * No Spring annotations needed here.
 * Will be used by controllers.
 */
public interface MyService {

    int method1(int a, int b);
    boolean method2(int a, int b);
    String method3(int a, boolean flag);
}