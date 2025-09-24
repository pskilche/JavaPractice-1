package com.kilches.generalpractice;

import com.sun.xml.internal.ws.addressing.WsaActionUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class TestClass1 {


    public static void main(String[] args) {

        int counter = 1;
        Employee emp = new Employee(1, "Parag");
        changeMe(emp, counter);
        System.out.println(" i = " + counter);
        System.out.println("Employee changed name = " + emp.getName());

/*        List<String> namesList = new ArrayList<>();
        namesList.add("PK");
        namesList.add(7);*/

        String name = "Parag Kilche";
        //aParg iKcleh

        System.out.println(swapMe(name));





    }

    static String swapMe(String str) {

        String[] strArr = str.split("");
        String[] newStrArr = new String[strArr.length];
        //Arrays.asList(strArr).stream().map( -> )
        int i, j, k;
        //Parag Kilche
        for(i=0,j=1, k=0;i<11;) {
            String str1 = strArr[i];
            String str2 = strArr[j];
            //if(str1 != " " || str2 != " ") {
                newStrArr[k] = str2;
                newStrArr[k+1] = str1;
                i = i+2;
                j = j+2;
                k = k+2;
           // }
        }


        for (int z=0;z<newStrArr.length;z++){
            System.out.println(newStrArr[z]);
        }
        return "";
    }


    static void changeMe(Employee e, int i) {

        i++;
        e.setName("Binu");

        e = new Employee();
        e.setName("Suma");

    }
}
