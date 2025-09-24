package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatedCharacter {

    public static void main(String[] args) {

        String input = "ilovejavatechie";

        String firstRepeatedCharacter = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(stringLongEntry -> stringLongEntry.getValue() > 1)
                .findFirst().get().getKey();

        System.out.println(firstRepeatedCharacter);
    }
}
