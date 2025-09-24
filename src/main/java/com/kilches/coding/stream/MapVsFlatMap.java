package main.java.com.kilches.coding.stream;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapVsFlatMap {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Parag", "Neha", "Abeer");

        List<String> upperCaseNames = names.stream()
                .map(s -> s.toUpperCase()).collect(Collectors.toList());

        System.out.println(upperCaseNames);

        List<List<String>> namesNested = Arrays.asList(
                Arrays.asList("Parag", "Mphan"),
                Arrays.asList("Abeer", "Paul"),
                Arrays.asList("Anil", "Sunil")
        );

        List<String> allNames = namesNested.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println(allNames);



    }
}
