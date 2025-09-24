package com.kilches.generalpractice;

import java.util.ArrayList;
import java.util.List;

/**
 * WAP to find factors(not factorial) of a number using recursion.
 */
public class FactorsOfANumber {

    public static void main(String[] args) {

        int number = 36;
        List<Integer> list = new ArrayList<>();

        /**
         * using non-recursion
        for(int i=1;i<=number;i++) {
            if(number % i == 0) {
                list.add(i);
            }
        }
        */

        //using recursion
        int i=1;
        while(i<=number) {


        }

        System.out.println(list);

    }
}
