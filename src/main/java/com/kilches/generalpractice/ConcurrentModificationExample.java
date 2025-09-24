package com.kilches.generalpractice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ConcurrentModificationExample {

    public static void main(String[] args) {
        System.out.println("Hello");
        List<String> strings = new ArrayList<>();
        strings.add("parag");
        strings.add("kilche");

        try {
            Iterator<String> itr = strings.iterator();
            while (itr.hasNext()) {
                strings.add("abeer");
            }

            System.out.println("my strings " + strings);
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
