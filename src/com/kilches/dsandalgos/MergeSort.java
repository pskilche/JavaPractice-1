package com.kilches.dsandalgos;


import java.util.Arrays;

/**
 * Merge two sorted arrays
 */
public class MergeSort {

    public static void main(String[] args) {

        int[] intArray1 = {4,10,66,75,87,101,213};
        int[] intArray2 = {7,9,14,26,71,83,90,123,190};

        int arrray1Length = intArray1.length;
        int array2Length = intArray2.length;

        int[] finalArray = new int[arrray1Length + array2Length];

        int i=0,j=0,k=0;
        while(i < arrray1Length && j < array2Length) {
            if(intArray1[i] < intArray2[j]) {
                finalArray[k] = intArray1[i];
                i++;
                k++;
            } else if (intArray1[i] > intArray2[j]) {
                finalArray[k] = intArray2[j];
                j++;
                k++;
            } else {
                finalArray[k] = intArray1[i];
                i++;
                j++;
                k++;
            }
        }

        if(j < array2Length-1) {
            while(j < array2Length) {
                finalArray[k] = intArray2[j];
                j++;
                k++;
            }
        } else if (i < arrray1Length-1) {
            while(i < arrray1Length) {
                finalArray[k] = intArray2[i];
                i++;
                k++;
            }
        }

        Arrays.stream(finalArray)
                .forEach(value -> System.out.print(" " + value));
    }
}
