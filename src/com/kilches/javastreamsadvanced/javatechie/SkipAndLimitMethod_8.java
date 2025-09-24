package com.kilches.javastreamsadvanced.javatechie;

import java.util.Arrays;
import java.util.List;

public class SkipAndLimitMethod_8 {

    public static void main(String[] args) {

        List<String> strList = Arrays.asList("today", "is", "Monday", "its", "start", "of", "the", "week");

        //from a list, skip the first and the last element and print the rest
        strList.stream().skip(1).limit(6).forEach(System.out::println);








        List<String> strList2 = Arrays.asList("today", "is", "Monday", "its", "start", "of", "the", "week");

















    }
}
