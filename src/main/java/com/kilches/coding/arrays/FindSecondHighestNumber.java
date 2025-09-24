package main.java.com.kilches.coding.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * find largest and second largest number
 */
public class FindSecondHighestNumber {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 5, 20, 8, 20, 7, 3, 15);
        List<Integer> topTwo = numbers.stream()
                                        .distinct()
                                        .sorted(Comparator.reverseOrder())
                                        .limit(2)
                                        .collect(Collectors.toList());

        if (topTwo.size() >= 2) {
            System.out.println("Largest: " + topTwo.get(0));
            System.out.println("Second Largest: " + topTwo.get(1));
        } else {
            System.out.println("Not enough unique numbers!");
        }


    }
}
