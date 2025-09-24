package main.java.com.kilches.java8features.stream.terminal;

import java.util.Arrays;
import java.util.List;

public class AnyAllNoneMatchOperationInStreams {

    public static void main(String[] args) {

        //Check conditions.
        List<Integer> numbers = Arrays.asList(9,4,2,50,12,1,7);
        boolean hasEven = numbers.stream().anyMatch(n -> n % 2 == 0);  // true

    }
}
