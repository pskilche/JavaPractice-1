package com.kilches.generalpractice;


import java.util.*;
import java.util.stream.Collectors;

/**
 * Find the first repeated character in a String
 */
public class FindTheFirstRepeatedCharacter {

    public static void main(String[] args) {

        String s = "dbszybgdei";

        //approach 1, Brute Force solution, 2 for loops
        for(int i=0;i<s.length()-2;i++) {
            for(int j=1;j<s.length()-3;j++){
                if(s.charAt(i) == s.charAt(j)) {
                    System.out.println(" first repeated char occurence is " + s.charAt(i));
                    return;
                }
            }
        }

        //approach 2, using Map
        Map<Character, Integer> characterMap = new HashMap();
        for(int i=0;i<s.length()-1;i++) {
            if(characterMap.get(s.charAt(i)) == 1) {
                System.out.println(characterMap);
                System.out.println("found repated character " + s.charAt(i));
            } else {
                characterMap.put(s.charAt(i), 1);
            }
        }

    }
}
