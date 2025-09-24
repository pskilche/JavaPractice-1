package com.kilches.generalpractice;

import java.util.Arrays;

public class ReverseString {

    public static void main(String[] args) {
        String str = "hello";
        char[] charArray = str.toCharArray();
        StringBuilder stringBuilder = new StringBuilder();
        for(int i=charArray.length-1;i>=0;i--) {
            stringBuilder = stringBuilder.append(charArray[i]);
        }
        System.out.println(stringBuilder);
    }
}
