package com.kilches.java8features.functions;

import java.util.function.Function;

public class FunctionsChaining {

    public static void main(String[] args) {

        Function<Integer,Integer> doubleIt = i -> 2*i;
        System.out.println("doubling function " + doubleIt.apply(2));

        Function<Integer,Integer> cubeIt = i -> i*i*i;
        System.out.println("cubing function " + cubeIt.apply(2));

        //joining
        System.out.println("First doubling and then cubing because of andThen " + doubleIt.andThen(cubeIt).apply(2));

        System.out.println("First cubing and then doubling because of compose " + doubleIt.compose(cubeIt).apply(2));
    }
}
