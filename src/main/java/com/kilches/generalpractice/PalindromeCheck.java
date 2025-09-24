package com.kilches.generalpractice;

public class PalindromeCheck {

    public static void main(String[] args) {

        String str = "kadak";
        palindromCheck(str);

    }

    private static void palindromCheck(String s) {

        boolean isPalindrom = true;
        int length = s.length();
        int i = 0;
        int j = length - 1;

        for(int k=0;k<(length/2)-1;k++){
            if(s.charAt(i) != s.charAt(j)) {
                isPalindrom = false;
            }
        }

        if(isPalindrom) {
            System.out.println("String is palindrome");
        } else {
            System.out.println("String not palindrome");
        }

    }
}
