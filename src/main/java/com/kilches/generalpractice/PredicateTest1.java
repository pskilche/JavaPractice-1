package com.kilches.generalpractice;

import java.util.function.Predicate;

public class PredicateTest1 {

    public static void main(String[] args) {
        Predicate<Integer> integerTest = i -> i > 100;
        if(integerTest.test(101)) {
            System.out.println("Integer number is greater than 100");
        } else {
            System.out.println("Integer number is less than 100");
        }
    }
}
