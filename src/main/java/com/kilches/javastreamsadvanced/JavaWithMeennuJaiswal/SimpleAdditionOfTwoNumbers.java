package com.kilches.javastreamsadvanced.JavaWithMeennuJaiswal;

import java.util.Arrays;
import java.util.List;

public class SimpleAdditionOfTwoNumbers {

    public static void main(String[] args) {

        List<Integer> numberes = Arrays.asList(6,44,3,9,32,91,45);

        Integer reduce = numberes.stream()
                .reduce(0, ((integer1, integer2) -> integer1 + integer2));
        System.out.println("Addition = " + reduce);
    }
}
