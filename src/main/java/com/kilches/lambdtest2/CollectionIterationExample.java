package com.kilches.lambdtest2;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class CollectionIterationExample {

    public static void main(String[] args) {
        List<Person> personList = Arrays.asList(
                new Person("FirstName1", "LastName1", 1),
                new Person("SecondName1", "SecondName1", 2),
                new Person("ThirdName1", "ThirdName1", 1),
                new Person("FourthName1", "FourthName1", 1)
        );

        System.out.println("Using Lambda for in loop");
        for(Person p:personList){
            System.out.println(p);
        }

        System.out.println("Using Lambda forEach loop");
        personList.forEach((p) -> System.out.println(p));
    }
}
