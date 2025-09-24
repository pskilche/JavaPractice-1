package com.kilches.generalpractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JavaStreamsExample1 {

    public static void main(String[] args) {

        List<String> rankList = Arrays.asList("one", "two", "three", "four", "five");

        List<String> appendedList = rankList.stream().map(s -> "appendTest " + s).collect(Collectors.toList());

        System.out.println(Arrays.toString(appendedList.toArray()));

    }
}
