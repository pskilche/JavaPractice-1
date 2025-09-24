package main.java.com.kilches.coding.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Sort Student Object using Java 8 Stream based on Name , if Name is same then sort on the Marks.
 */
public class SortStudent {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Parag", 80),
                new Student("Neha", 90),
                new Student("Abeer", 85),
                new Student("Neha", 70),
                new Student("Parag", 95)
        );

        List<Student> sortedList = students.stream()
                .sorted(Comparator.comparing(Student::getName).thenComparing(Student::getMarks))
                .collect(Collectors.toList());
        sortedList.forEach(System.out::println);

    }
}
