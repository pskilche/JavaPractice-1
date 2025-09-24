package main.java.com.kilches.java8features.stream.intemediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterOpertaionStreams {

    public static void main(String[] args) {

        //Keep elements matching a condition.
        List<Integer> numbers = Arrays.asList(90,3,66,32,1,9,8,2);
        List<Integer> evenNumbersList = numbers.stream().filter(integer -> integer % 2 == 0).collect(Collectors.toList());
        evenNumbersList.forEach(System.out::println);

    }
}
