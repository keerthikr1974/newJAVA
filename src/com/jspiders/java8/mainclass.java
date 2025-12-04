package com.jspiders.java8;
interface run{
    public void test();
    public static void count(){
        System.out.println("this is static-count() of run interface");
    }
    public default void view(){
        System.out.println("this is default(non static)-view() of run interface");
    }
}

class demo implements run {
    @Override
    public void test() {
        System.out.println("overriding test() in demo class");
    }
}

class sample implements run{
    @Override
    public void test(){
        System.out.println("overriding test() in sample class");
    }
}
public class mainclass {
    public static void main(String[] args) {
        System.out.println("program starts...");

        run.count();

        demo d1 = new demo();
        d1.view();

        sample s1 = new sample();
        s1.view();

        System.out.println("program ends...");
    }
}
