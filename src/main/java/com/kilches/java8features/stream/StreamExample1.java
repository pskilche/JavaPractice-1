package main.java.com.kilches.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExample1 {

    public static void main(String[] args) {

/*        List<String> people = Arrays.asList("Sonia", "Ketan", "Michael", "John");

        people.stream().forEach(p -> System.out.println(p));

        List<String> sortedList = people.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedList);*/



        List<String> names = Arrays.asList("Parag", "Abeer", "Neha");
        List<String> sortedName = names.stream().sorted().collect(Collectors.toList());
        sortedName.forEach(System.out::println);
    }



}
