package com.kilches.java8lambdabasicsbykoushik;

public class HelloWorldGreeting implements Greeting{


    @Override
    public void perform() {
        System.out.println("Hello World!");
    }
}
