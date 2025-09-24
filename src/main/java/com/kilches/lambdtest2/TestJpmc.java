package com.kilches.lambdtest2;

import java.util.*;

public class TestJpmc {

    //anagram same number of charatcer
    //add and dad
    //left & felt
    //same characters and oder is diff

    //input array of string and give all anagrams
    //e.g. ab, ba, cd, bd, db

    //print ab & ba are anagrams /

    //list of strings
    //print all the anagrams


    public static void main(String[] args) {


        String[] inputArray = new String[]{"ab", "ba", "cd", "bd", "db"};


/*        String str1 = "ab";
        String[] strArray1 = str1.split(""); //a,b

        String str2 = "ba";
        String[] strArray2 = str2.split(""); //b,a

        Map<String, String> baseMap = new HashMap<>();
        baseMap.put()*/


        //ab
        //ab [ab]
        //ba
        //sort bb, ab
        //lookup in the map
        //if you find it, add ba to the values
        //ab[ab,ba]

        //cd
        //sort
        //check in map if cd prsent as key
        //i not present add new key and value cd->cd
        //dc comes
        //sort it, becomes cd
        //check if, cd present in map
        //if yes, add to the value cd -> [cd ,dc]

        //ab[ab,ba]
        //cd[cd,dc]
        //


        Map<String, List<String>> baseMap = new HashMap<>();
       /* for (int i = 0; i < inputArray.length; i++) {
            String sortedString = inputArray[i];
            if(!baseMap.containsKey(sortedString)){
                baseMap.put(inputArray[i],
            }
            //baseMap.put(inputArray[i], Arrays.asList(inputArray[i].split("")));
        }*/
        System.out.println(baseMap);
    }
}


        /*baseMap.put("ab", ("a", "b"));








        Set<String> strSet = new HashSet<>();



        for(int i=0;i< inputArray.length;i++){
            if(strSet.contains(inputArray[i])){
                System.out.println("This is an anagram");
            }
        }

    }
    */







