package com.kilches.javastreamsadvanced.javatechie.basics;

import java.util.ArrayList;
import java.util.List;

public class ForEachDemo {

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Murrit");
        names.add("john");
        names.add("piter");
        names.add("marek");
        names.add("mac");

        names.stream().forEach(System.out::println);








    }
}
