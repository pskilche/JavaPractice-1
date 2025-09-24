package main.java.com.kilches.java8features.stream.intemediate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapOperationStreams {

    public static void main(String[] args) {

        //Flatten nested structures.
        List<List<String>> nestedList = Arrays.asList(
               Arrays.asList("india1", "india2", "india3"),
                Arrays.asList("usa1", "usa2", "usa3")
        );

        List<String> collect = nestedList.stream().flatMap(strings -> strings.stream()).collect(Collectors.toList());
        collect.forEach(System.out::println);

    }
}
