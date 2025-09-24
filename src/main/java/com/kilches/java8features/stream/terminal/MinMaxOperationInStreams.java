package main.java.com.kilches.java8features.stream.terminal;

import java.util.Arrays;
import java.util.List;

public class MinMaxOperationInStreams {

    public static void main(String[] args) {

        //Find min/max with comparator.
        List<Integer> numbers = Arrays.asList(9,4,2,50,12,1,7);
        int max = numbers.stream().max(Integer::compare).get(); // 5

    }
}
