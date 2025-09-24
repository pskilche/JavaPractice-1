package com.kilches.generalpractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GeneralTest1 {

    public static void main(String[] args) {

        List<Integer> number = Arrays.asList(1,5,3,2);
        List<Integer> result = number.stream().map(s -> s*s).collect(Collectors.toList());
        System.out.println(result);


        Runnable runnable = () -> System.out.println("hey");
        runnable.run();


    }
}
