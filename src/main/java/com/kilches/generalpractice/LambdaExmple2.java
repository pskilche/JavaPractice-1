package com.kilches.generalpractice;

public class LambdaExmple2 {

    public static void main(String[] args) {
        TestForLambda testForLambda = (s) -> {
            System.out.println("drawing a " + s);
            return "returnValue " + s;
        };
        System.out.println(testForLambda.testMe("circle"));
    }
}


interface TestForLambda {

    String testMe(String shape);
}