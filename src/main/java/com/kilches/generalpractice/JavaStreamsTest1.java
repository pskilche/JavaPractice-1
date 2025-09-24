package com.kilches.generalpractice;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class JavaStreamsTest1 {

    public static void main(String[] args) {
        List<String> colors = Arrays.asList("blue", "yellow", "purple", "green", "black", "purple");

        //foreach
        colors.forEach(color -> System.out.println("True " + color));

        //map
        List<String> updatedColors1 = colors.stream().map(color -> "dark " + color).collect(Collectors.toList());
        System.out.println(updatedColors1);

        //filter
        List<String> filteredColors1 = colors.stream().filter(color -> color.length() > 4 && color.length() <7).collect(Collectors.toList());
        System.out.println(filteredColors1);

        //distinct
        colors.stream().distinct().forEach(color -> System.out.print(color +" "));
        System.out.println();

        //sorted
        colors.stream().sorted().forEach(color -> System.out.print(color +" "));

        //colors.stream().

        //predicate


    }

    public static Predicate<String> getLongStrings(String color){
        return c -> c.length() > 4 && c.length() < 7;
    }


}
