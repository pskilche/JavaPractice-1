package main.java.com.kilches.java8features.predicate;

import com.sun.org.apache.xpath.internal.objects.XNumber;

import java.util.function.Predicate;

public class PredicateDemo1 {

    public static void main(String[] args) {

        Predicate<Integer> isEven = number -> number%2 == 0;
        System.out.println(isEven.test(20));
    }
}
