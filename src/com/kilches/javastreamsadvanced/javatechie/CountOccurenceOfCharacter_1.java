package com.kilches.javastreamsadvanced.javatechie;


import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * This is from JavaTechie Youtube channel
 * https://www.youtube.com/watch?v=1Ps5F1PU72M&list=PLVz2XdJiJQxzrdrpglCv_nWIO5CDIqOVj&index=18
 *
 * 1. Java program to count the occurence of each character in a String
 */
public class CountOccurenceOfCharacter_1 {

    public static void main(String[] args) {
        String input = "ilovejavatechie";
        String[] results = input.split("");

        Map<String, Long> collect = Arrays.stream(results)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);











        //occurence of each character in a string
        String str2 = "ilovejavatechie";





    }


}
