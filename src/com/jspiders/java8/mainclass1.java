package com.jspiders.java8;

interface run3{
    public default void test(){
        System.out.println("this is default(non static)-test() of run3 interface");
    }
}
interface run4{
    public default void test(){
        System.out.println("this is default(non static)-test() of run4 interface");
    }
}
class sample1 implements run3, run4{
    @Override
    public void test() {
        System.out.println("this is test() of run3 interface");
        run3.super.test();
        run4.super.test();
    }
}

public class mainclass1 {
    public static void main(String[] args) {
        System.out.println("program starts...");

        sample1 s1 = new sample1();
        s1.test();

        System.out.println("program ends...");
    }
}