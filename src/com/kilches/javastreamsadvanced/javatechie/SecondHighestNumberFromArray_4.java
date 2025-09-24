package com.kilches.javastreamsadvanced.javatechie;

import java.util.*;

/**
 * 4. Find the second the highest number from the given array
 */

public class SecondHighestNumberFromArray_4 {

    public static void main(String[] args) {

        int[] numbers = {5,9,11,2,8,21,1};

        Integer integer = Arrays.stream(numbers).boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().get();
        System.out.println("second highest number = " + integer);











            //second highest number from a given array
            int[] numbers2 = {5,9,11,2,8,21,1};






















    }
}
