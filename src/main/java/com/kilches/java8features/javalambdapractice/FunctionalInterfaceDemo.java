package com.kilches.java8features.javalambdapractice;

@FunctionalInterface
public interface FunctionalInterfaceDemo {

    void singleAbstractDemo();

    default void printName(){
        System.out.println("Welcome to first demo");
    }

    default void printName2(){
        System.out.println("Wecome to first demo 2");
    }
}
