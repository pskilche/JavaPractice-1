package main.java.com.kilches.coding.arrays;

/**
 * Write a program without using any Java API to list all Number and String and if it's duplicate or not in below String:
 * "10,100,Mishra,Mishra10,100,9"
 */
public class DuplicatesInArray {

    public static void main(String[] args) {

        String[] strArray = {"10","100","Mishra","Mishra10","100","9"};
        for(int i=0;i<strArray.length-1;i++) {
            for(int j=i+1;j<strArray.length;j++){
                if(strArray[i].equals(strArray[j])) {
                    System.out.println(strArray[i] + " is duplicate");
                }
            }
        }


    }
}
