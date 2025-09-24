package com.kilches.lambdtest2;

import java.util.function.Predicate;

public class PredicateTest {

    public static void main(String[] args) {
        Predicate<String> predicate = (s) -> s.length() > 5;
        if(predicate.test("Hello World")) {
            System.out.println("Length greater than 5");
        } else {
            System.out.println("Length less than 5");
        }


    }
}
