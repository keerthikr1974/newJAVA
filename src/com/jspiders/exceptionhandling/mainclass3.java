package com.jspiders.exceptionhandling;

public class mainclass3 {

    public static void test() throws InterruptedException{
        Thread.sleep(200);
    }
    public static void main(String[] args) {
        System.out.println("program starts...");

        try{
            test();
        }
        catch(Exception e){
            e.printStackTrace();
        }

        System.out.println("program ends...");
    }
}
