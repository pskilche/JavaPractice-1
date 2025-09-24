package com.kilches.generalpractice;

public class SingletonClass {


    private static SingletonClass singletonClass;

    private SingletonClass(){

    }

    public static SingletonClass getSingletonClass() {
        if(singletonClass == null) {
            synchronized (SingletonClass.class){
                singletonClass = new SingletonClass();
            }
        }
        return singletonClass;
    }
}
