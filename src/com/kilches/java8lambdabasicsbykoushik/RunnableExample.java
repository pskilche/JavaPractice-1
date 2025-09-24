package com.kilches.java8lambdabasicsbykoushik;

public class RunnableExample {

    public static void main(String[] args) {

        Thread myThread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("printed inside Runnable");
            }
        });

        myThread.start();


        Thread myLambdaThread = new Thread( ()->System.out.println("printed inside lambda"));
        myLambdaThread.run();


    }
}
