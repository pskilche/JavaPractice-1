package com.kilches.java8lambdabasicsbykoushik;

public class Greeter {


    public void greet(Greeting greeting){
        greeting.perform();
    }

    public static void main(String[] args) {
        Greeter greeter = new Greeter();
        Greeting greeting = new HelloWorldGreeting();
        greeter.greet(greeting);

        Greeting myLabdaExpression = () -> System.out.println("Hello World!");
    }
}

