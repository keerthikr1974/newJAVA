package com.jspiders.p1;

public class mainclass {
    public static void main(String[] args) {
        System.out.println("program starts...");

        demo d1 = new demo();
        d1.test();
        System.out.println("d1.v1 : "+ d1.v1);
        d1.v1=500;
        System.out.println("d1.v1 : "+ d1.v1);
        d1.test2();
        System.out.println("program ends...");
    }


}
