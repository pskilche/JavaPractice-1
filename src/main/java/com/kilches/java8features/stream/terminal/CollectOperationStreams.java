package main.java.com.kilches.java8features.stream.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectOperationStreams {

    public static void main(String[] args) {

        //Gather results into collection.
        List<String> names = Arrays.asList("parag", "abeer", "neha");
        Set<String> set = names.stream().collect(Collectors.toSet());
    }
}
