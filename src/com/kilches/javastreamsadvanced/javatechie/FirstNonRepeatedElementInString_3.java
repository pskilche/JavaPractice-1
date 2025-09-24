package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 3. FirstNonRepeatedElementInString
 */
public class FirstNonRepeatedElementInString_3 {

    public static void main(String[] args) {

        String input = "ilovejavatechie";

        String firstNonRepeatedCharacter = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(stringLongEntry -> stringLongEntry.getValue() == 1)
                .findFirst().get().getKey();

        System.out.println(firstNonRepeatedCharacter);








        //find first non-repeated character
        String str2 = "ilovejavatechie";
















    }
}
