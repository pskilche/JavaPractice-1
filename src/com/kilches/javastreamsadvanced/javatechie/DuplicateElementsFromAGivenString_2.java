package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 2. Java Program to find all duplicate element from a given string
 */
public class DuplicateElementsFromAGivenString_2 {

    public static void main(String[] args) {

        String input = "ilovejavatechie";
        List<String> stringWithMultipleOccurence = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                        .entrySet().stream().filter(stringLongEntry -> stringLongEntry.getValue() > 1)
                        .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println(stringWithMultipleOccurence);









        //duplicate elements from a given string
        String str2 = "ilovejavatechie";











    }
}
