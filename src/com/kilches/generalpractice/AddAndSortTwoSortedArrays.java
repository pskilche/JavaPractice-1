package com.kilches.generalpractice;

import java.util.Arrays;

public class AddAndSortTwoSortedArrays {

    public static void main(String[] args) {

        int[] intArray1 = new int[]{3,7,9,45,99,105};
        int[] intArray2 = new int[]{5,11,42,67,99,100,108,202,556,998};

        int[] mergedArray = new int[intArray1.length+intArray2.length];

        //approach 1
        int mergedArrayIndex = 0;
        int i=0,j=0;
        while(i<intArray1.length){
            while(j<intArray2.length){
                if(i< intArray1.length && intArray1[i] <= intArray2[j] ) {
                    mergedArray[mergedArrayIndex] = intArray1[i];
                    i++;
                } else if(j < intArray2.length) {
                    mergedArray[mergedArrayIndex] = intArray2[j];
                    j++;
                }
                mergedArrayIndex++;
            }
        }

        if(i < intArray1.length-1) {
            for(;i<intArray1.length;i++){
                mergedArray[mergedArrayIndex] = intArray1[i];
            }
        }

        if(j < intArray2.length-1) {
            for(;j<intArray2.length;j++){
                mergedArray[mergedArrayIndex] = intArray2[j];
            }
        }

        System.out.println("merged Array = " + mergedArray);
        Arrays.stream(mergedArray).forEach(System.out::println);

    }
}
