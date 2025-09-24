package com.kilches.javastreamsadvanced.javatechie;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 7. nThHighestSalary
 */
public class nThHighestSalary {

    public static void main(String[] args) {

        Map<String, Integer> empSalaries = new HashMap<>();
        empSalaries.put("anil", 1000);
        empSalaries.put("bhavna", 1300);
        empSalaries.put("micael", 1500);
        empSalaries.put("tom", 1600);
        empSalaries.put("aniket", 1200);
        empSalaries.put("daniel", 1700);
        empSalaries.put("james", 1400);

        Map.Entry<String, Integer> nthHighestSalary = getNthHighestSalary(2, empSalaries);
        System.out.println(nthHighestSalary);


        Map<String, Integer> empSalaries2 = new HashMap<>();
        empSalaries2.put("anil", 1000);
        empSalaries2.put("bhavna", 1200);
        empSalaries2.put("micael", 1000);
        empSalaries2.put("tom", 1300);
        empSalaries2.put("aniket", 1200);
        empSalaries2.put("daniel", 1300);
        empSalaries2.put("james", 1200);

        //System.out.println(getNthHighestSalary(2, empSalaries2));


        System.out.println(getDynamicNthHighestSalary(2, empSalaries2));








        Map<String, Integer> empSalaries3 = new HashMap<>();
        empSalaries2.put("anil", 1000);
        empSalaries2.put("bhavna", 1200);
        empSalaries2.put("micael", 1000);
        empSalaries2.put("tom", 1300);
        empSalaries2.put("aniket", 1200);
        empSalaries2.put("daniel", 1300);
        empSalaries2.put("james", 1200);




















    }

    //this is version 1, this is not optimized
    private static Map.Entry<String, Integer> getNthHighestSalary(int num, Map<String, Integer> empSalaries) {
        return empSalaries.entrySet().stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                .collect(Collectors.toList())
                .get(num-1);
    }

    //version 2, more optimized
    private static Map.Entry<Integer, List<String>> getDynamicNthHighestSalary(int num, Map<String, Integer> empSalaries) {
        return empSalaries.entrySet().stream()
                .collect(Collectors.groupingBy(Map.Entry::getValue,
                        Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                ))
                .entrySet()
                .stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByKey()))
                .collect(Collectors.toList())
                .get(num-1);
    }






























}
