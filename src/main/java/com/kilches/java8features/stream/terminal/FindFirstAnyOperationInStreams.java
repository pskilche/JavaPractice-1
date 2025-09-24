package main.java.com.kilches.java8features.stream.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirstAnyOperationInStreams {

    public static void main(String[] args) {

        //Get first or any element.
        List<Integer> numbers = Arrays.asList(9,4,2,50,12,1,7);
        Optional<Integer> first = numbers.stream().findFirst(); // 1

    }
}
