package com.kilches.lambdtest2;

import java.util.Optional;

public class OptionalTest {

    public static void main(String[] args) {

        String[] strArr = new String[]{"Hello", "Hi", "Hey"};
        Optional<String> optional = Optional.ofNullable(strArr[1]);
        if(optional.isPresent()){
            System.out.println("present");
        } else{
            System.out.println("not present");
        }

    }
}
