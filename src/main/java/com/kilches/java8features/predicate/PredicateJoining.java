package com.kilches.java8features.predicate;

import java.util.function.Predicate;

public class PredicateJoining {

    public static void main(String[] args) {
        Predicate<String> checkLength = s -> s.length() >= 5;
        System.out.println("Length of the string is greater than 5 " + checkLength.test("Test length"));

        Predicate<String> checkLengthEven = s -> s.length() % 2 == 0;
        System.out.println("Is legth of the strinf even " + checkLengthEven.test("Testing even"));

        //joining 2 Predicates with AND
        System.out.println("joining with AND " + checkLength.and(checkLengthEven).test("This is AND join test"));

        //joining 2 Predicates with OR
        System.out.println("joining with OR " + checkLength.or(checkLengthEven).test("This is OR join test"));

        //Predicates with NEgate
        System.out.println("Predicate with Negate " + checkLength.negate().test("This is Negate test"));

    }
}
