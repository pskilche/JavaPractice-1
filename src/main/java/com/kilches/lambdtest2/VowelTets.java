package com.kilches.lambdtest2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class VowelTets {

    public static void main(String[] args) {

        List<String> vowels = Arrays.asList("a", "e", "i", "o", "u");
        String input = "hexawareinterview";

        List<Integer> collect = Arrays.stream(input.split(""))
                .filter(s -> vowels.contains(s))
                .map(s -> input.indexOf(s))
                .collect(Collectors.toList());

        System.out.println(collect);

    }
}
