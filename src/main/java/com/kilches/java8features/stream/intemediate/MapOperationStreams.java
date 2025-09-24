package main.java.com.kilches.java8features.stream.intemediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapOperationStreams {

    public static void main(String[] args) {

        //Transform each element.
        List<String> names = Arrays.asList("parag", "abeer", "neha");
        List<String> upperCaseNames = names.stream().map(String::toUpperCase).collect(Collectors.toList());
        upperCaseNames.forEach(System.out::println);


    }
}
