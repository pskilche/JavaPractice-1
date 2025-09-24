package com.kilches.java8features.predicate;

import java.util.function.Predicate;

public class PredicateFunctionDemo {

    public static void main(String[] args) {
        Predicate<String> checkLength = s -> s.length() > 5;
        System.out.println("Length of the string is greater than 5 " + checkLength.test("test predicate"));
    }
}
