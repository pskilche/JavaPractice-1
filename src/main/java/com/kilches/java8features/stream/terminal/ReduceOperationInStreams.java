package main.java.com.kilches.java8features.stream.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ReduceOperationInStreams {

    public static void main(String[] args) {


        List<Integer> numbers = Arrays.asList(9,4,2,50,12,1,7);

        //sum of all numbers
        Optional<Integer> sum = numbers.stream().reduce((a, b) -> a + b);
        System.out.println(sum.get());

        //maximum value
        Optional<Integer> maxNumber = numbers.stream().reduce((a, b) -> a > b ? a : b);
        System.out.println(maxNumber.get());

        //String concatenation
        List<String> names = Arrays.asList("Parag", "Neha" , "Abeer");
        Optional<String> concatenatedStrings = names.stream().reduce((a, b) -> a + " " + b);
        System.out.println(concatenatedStrings.get());

    }
}
