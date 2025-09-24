package main.java.com.kilches.generalpractice;

public class Palindrome {

    public static void main(String[] args) {

        String str = "racecar";
        int length = str.length()/2;
        boolean isPalindrome = true;

        for(int i=0, j=str.length()-1;i<length && j>length;i++,j--) {

            if(str.charAt(i) != str.charAt(j)) {
                System.out.println("found unequal character " + str.charAt(i) + " and " + str.charAt(j));
                isPalindrome = false;
            }
        }

        System.out.println(" isPalindrome = " + isPalindrome);
    }
}
