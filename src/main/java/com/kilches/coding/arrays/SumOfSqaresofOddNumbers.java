package main.java.com.kilches.coding.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * find sum of the square of the odd number from same array
 */
public class SumOfSqaresofOddNumbers {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 5, 20, 8, 20, 7, 3, 15);
        Optional<Integer> sum = numbers.stream()
                .filter(number -> number % 2 != 0)
                .map(n -> n*n)
                .reduce((a,b) -> a+b);

        System.out.println(sum.get());

    }
}
