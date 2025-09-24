package main.java.com.kilches.java8features.stream.intemediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortedOperationStreams {

    public static void main(String[] args) {

        //Sort elements.
        List<String> names = Arrays.asList("Neha","Parag","Abeer");
        List<String> sorted = names.stream().sorted().collect(Collectors.toList()); // [Abeer, Neha, Parag]
    }
}
