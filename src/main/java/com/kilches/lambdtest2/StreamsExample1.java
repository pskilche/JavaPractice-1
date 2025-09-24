package com.kilches.lambdtest2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsExample1 {

    public static void main(String[] args) {

        List<Person> personList = Arrays.asList(
                new Person("FirstName1", "LastName1", 1),
                new Person("SecondName1", "SecondName1", 2),
                new Person("ThirdName1", "ThirdName1", 1),
                new Person("FourthName1", "FourthName1", 1)
        );

         //personList.stream().filter(p -> p.getFirstName().startsWith("F")).forEach(System.out::println);
        List<Person> filteredList1 = personList.stream().filter(p -> p.getFirstName().startsWith("F")).collect(Collectors.toList());
        System.out.println(filteredList1);

    }
}
