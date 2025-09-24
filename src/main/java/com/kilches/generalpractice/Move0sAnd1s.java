package com.kilches.generalpractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Move0sAnd1s {
    public static void main(String[] args) {
        int[] intArray= {0,1,1,0,1,1,1,0,1,0,1};
        int[] resultArray= new int[intArray.length];
        int i=0;
        int j=intArray.length-1;
        for(int k=0;k<intArray.length;k++) {
            int u = intArray[k];
            if(u == 0) {
                resultArray[i] = 0;
                i++;
            } else {
                resultArray[j] = 1;
                j--;
            }
        }
        //List resultList = Arrays.asList(resultArray);
        for(int z=0;z<resultArray.length;z++) {
            System.out.println(resultArray[z]);
        }
    }
}
