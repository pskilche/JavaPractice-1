package com.kilches.java8features.optional;

import java.util.Arrays;
import java.util.Optional;

public class OptionalTest1 {

    public static void main(String[] args) {

        String str = "hello";
        Optional<String> s = Optional.ofNullable(str);
        if(s.isPresent()) {
            System.out.println("found value");
            System.out.println(s.get());
        }

    }
}
