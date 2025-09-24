package com.kilches.javastreamsadvanced.JavaWithMeennuJaiswal;

import java.util.Arrays;
import java.util.List;

public class FindMaxIntegerInList {

    public static void main(String[] args) {
        List<Integer> numberes = Arrays.asList(6,44,3,9,32,91,45);
        Integer max = numberes.stream()
                .reduce(Integer::max).get();
        System.out.println(max);
    }
}
