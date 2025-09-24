package main.java.com.kilches.java8features.stream.intemediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LimitAndSkipOperationsStream {

    public static void main(String[] args) {

        //limit(n) → take first n elements.
        //skip(n) → skip first n elements.

        List<Integer> nums = Arrays.asList(1,2,3,4,5);
        System.out.println(nums.stream().limit(3).collect(Collectors.toList())); // [1,2,3]
        System.out.println(nums.stream().skip(2).collect(Collectors.toList()));  // [3,4,5]
    }
}
