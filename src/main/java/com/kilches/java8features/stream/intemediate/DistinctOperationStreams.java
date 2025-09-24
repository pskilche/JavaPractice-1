package main.java.com.kilches.java8features.stream.intemediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctOperationStreams {

    public static void main(String[] args) {

        //Remove duplicates.
        List<Integer> nums = Arrays.asList(1,2,2,3,3,4);
        List<Integer> uniq = nums.stream().distinct().collect(Collectors.toList());
    }
}
