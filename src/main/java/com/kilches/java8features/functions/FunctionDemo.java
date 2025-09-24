package com.kilches.java8features.functions;

import java.util.function.Function;

public class FunctionDemo {

    public static void main(String[] args) {
        Function<Integer,Integer> sqareMe = i -> i*i;
        System.out.println("Square of 5 is " + sqareMe.apply(5));
    }
}
