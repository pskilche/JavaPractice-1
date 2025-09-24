package com.kilches.java8lambdabasicsbykoushik;

import java.util.Arrays;
import java.util.List;

public class CollectionIterationExample {

    public static void main(String[] args) {

        List<Person> people = Arrays.asList(
                new Person("Charles", "Dickens", 60),
                new Person("Lewis", "Caroll", 42),
                new Person("Thomas", "Carlyle", 51),
                new Person("Charlotte", "Bronte", 45),
                new Person("Mathew", "Arnold", 39)
        );

        for(Person p:people){
            System.out.println(p);
        }

        //using lambda forEach
        people.forEach(p -> System.out.println(p));

    }
}
