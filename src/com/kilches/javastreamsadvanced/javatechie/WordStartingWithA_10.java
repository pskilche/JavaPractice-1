package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.stream.Stream;

/**
 * get words starting with "A" ( capital letter)
 */
public class WordStartingWithA_10 {

    public static void main(String[] args) {

        String[] strArray = { "Abc", "def", "xyz", "Abc"};
        Arrays.stream(strArray)
                .filter(s -> s.startsWith("A"))
                        .forEach(System.out::println);
    }
}
