package main.java.com.kilches.java8features.consumer;

import java.util.function.Consumer;

public class ConsumerTest1 {

    public static void main(String[] args) {

        Consumer<String> printer = s -> System.out.println("Hello " + s);
        printer.accept("Parag");
    }
}
