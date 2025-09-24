package com.kilches.java8lambdabasicsbykoushik;

public class LambdaExample1 {

    public static void main(String[] args) {
        LambdaInteface lambdaInteface = (int a, int b) -> {
            return a+b;
        };

        System.out.println(lambdaInteface.add(2,3));
    }

}
