package com.kilches.java8lambdabasicsbykoushik;

public class MethodReferenceExample2 {

    public static void main(String[] args) {

        //Thread t = new Thread(() -> printMessage());
        Thread t = new Thread(MethodReferenceExample2::printMessage);
        t.start();
    }

    public static void printMessage() {
        System.out.println("Hello");
    }
}
