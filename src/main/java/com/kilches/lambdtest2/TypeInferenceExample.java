package com.kilches.lambdtest2;

public class TypeInferenceExample {

    public static void main(String[] args) {

        StringLengthLambda stringLengthLambda = (String s) -> s.length();
        System.out.println(stringLengthLambda.calculateLength("Hello Lambda"));

    }

    interface StringLengthLambda{
        int calculateLength(String str);
    }
}
