package com.kilches.generalpractice;

import com.apple.eawt.AppEvent;

interface Drawable1 {
    public String draw(String str);
}

public class LambdaExample1 {

    public static void main(String[] args) {

        Drawable1 drawable1 = (String s1) ->
        {
            System.out.println("Drawring " + s1);
            return "s1";
        };
        drawable1.draw("circle");
    }
}
