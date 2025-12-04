package com.jspiders.p1;

public class demo {

    public int v1 = 10;
    protected double a = 2.5;
    long b = 55;
    private static float c = 8.5f;
    private String e = "HELLO";

    public void test(){
        System.out.println("this is public test()");
    }
    protected void test1(){
        System.out.println("this is protected test1()");
    }
    void test2(){
        System.out.println("this is package level test2()");
    }

    public static void main(String[] args) {
        System.out.println("c : "+c);
        demo d3 = new demo();
        System.out.println("d3.e : "+d3.e);
        d3.e = "hi";
        System.out.println("d3.e : "+d3.e);
    }
}
