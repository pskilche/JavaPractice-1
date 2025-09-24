package com.kilches.lambdtest2;

public class HelloWorldGreeting implements Greeting{

    @Override
    public void perform() {
        System.out.println("Hello World!");
    }
}
