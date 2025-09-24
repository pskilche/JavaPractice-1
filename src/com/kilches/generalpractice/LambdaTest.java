package com.kilches.generalpractice;

public class LambdaTest {

    public static void main(String[] args) {


        Thread t = new Thread(() -> System.out.println(""));

        FunctInterface1 functionalImpl1 = () -> System.out.println("Test");
        functionalImpl1.method1();

        FunctionalInterface2 functionalInterface2Impl = (a, b) -> System.out.println(a+b);
        functionalInterface2Impl.add(2,3);
    }
}
