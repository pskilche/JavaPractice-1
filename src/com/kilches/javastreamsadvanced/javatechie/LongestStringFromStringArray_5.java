package com.kilches.javastreamsadvanced.javatechie;


import java.util.Arrays;

/**
 * 5. Find longest String from given array
 */
public class LongestStringFromStringArray_5 {

    public static void main(String[] args) {

        String[] strArray = {"java", "techie", "springboot", "microservices"};
        String longestString = Arrays.stream(strArray)
                .reduce((word1, word2) -> word1.length() > word2.length()?word1:word2)
                .get();

        System.out.println("longestString = " + longestString);








        //longest string from given array
























    }



}
