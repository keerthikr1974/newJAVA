package com.jspiders.p2;

import com.jspiders.p1.demo;

public class sample extends demo{
    public static void main(String[] args) {
        System.out.println("program starts...");

        //com.jspiders.p1.demo d1 = new com.jspiders.p1.demo();

        demo d1 = new demo();
        d1.test();

        sample s2 = new sample();
        s2.test1();
        System.out.println("s2.a : "+s2.a);
        s2.a = 5.6;
        System.out.println("s2.a : "+s2.a);



        System.out.println("program ends...");
    }
}
