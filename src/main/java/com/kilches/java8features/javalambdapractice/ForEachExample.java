package com.kilches.java8features.javalambdapractice;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ForEachExample {

    public static void main(String[] args) {
        List<Person> persons = Arrays.asList(
                new Person(1, "Parag", "Kilche"),
                new Person(2, "Nikhil", "Sarwade"),
                new Person(3, "Amber", "Jande"),
                new Person(3, "Keyur", "Jamkhede")
        );

        Predicate<Person> predicate = p1 -> p1.getFirstName().startsWith("J");

        persons.stream().filter(p -> p.getLastName().startsWith("J")).forEach(System.out::println);

        //persons.forEach(p -> System.out.println("new " + p.getFirstName()));

    }
}
