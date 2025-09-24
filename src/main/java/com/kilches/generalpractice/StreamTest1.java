package com.kilches.generalpractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamTest1 {

    public static void main(String[] args) {

        List<Integer> integers = Arrays.asList(50, 3, 17, 18, 88, 73, 1, 99, 42);
        integers.stream().sorted().forEach(System.out::println);

        List<String> stringList = Arrays.asList("Hasan", "Chandan", "Raju", "Anthony", "Jack", "Chirag");
        stringList.stream().map(s -> s.toUpperCase()).forEach(System.out::println);
    }
}
