package com.kilches.generalpractice;

public class LambdaExample3 {

    public static void main(String[] args) {
        Shape shape = name -> System.out.println("I am drawing " + name);
        shape.draw("circle");
    }
}


interface Shape{

    void draw(String name);
}