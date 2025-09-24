package com.kilches.java8features.javalambdapractice;

public class MethodReferencingDemo {

    public static void main(String[] args) {

        FunctionalInterfaceDemo functionalInterfaceDemo = Test ::testImplementation;
        functionalInterfaceDemo.singleAbstractDemo();
        //FunctionalInterfaceDemo f = () -> System.out.println("Implementation of SAM");
        //f.singleAbstractDemo();
    }
}

class Test{
    public static void testImplementation(){
        System.out.println("This is test implementation of your abstract method");
    }
}
