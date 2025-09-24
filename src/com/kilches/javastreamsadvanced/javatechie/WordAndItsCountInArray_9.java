package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * ) word as key & count as value using
 */
public class WordAndItsCountInArray_9 {

    public static void main(String[] args) {
        String[] strArray = { "Abc", "def", "xyz", "Abc"};

        Map<String, Long> wordAndCount = Arrays.stream(strArray)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(wordAndCount);
    }
}
