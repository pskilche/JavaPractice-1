package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 6. Find all the elements from an array which start with 1
 */
public class AllArrayElementsStartingWith1_6 {

    public static void main(String[] args) {

        int[] numbers = {5,9,11,2,8,21,1};

        List<String> strArray = Arrays.stream(numbers).boxed()
                .map(integer -> integer + "")
                .filter(s -> s.startsWith("1"))
                .collect(Collectors.toList());

        System.out.println("numbers starting with 1 are " + strArray);








        //All elements starting with 1
        int[] numbers2 = {5,9,11,2,8,21,1};

























    }
}
