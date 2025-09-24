package main.java.com.kilches.java8features.stream.terminal;

import java.util.Arrays;
import java.util.List;

public class ForEachOperationStreams {

    public static void main(String[] args) {

        //Iterate and perform action.
        List<String> names = Arrays.asList("parag", "abeer", "neha");
        names.forEach(System.out::println);
    }


}
