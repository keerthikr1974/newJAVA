package com.jspiders.threads.executerframework.scheduled;
class demo{
    private int value = 0;
    public void increment(){
        value++;
    }
    public void decrement(){
        value--;
    }
    public void showValue(){
        System.out.println(value);
    }
}
public class main1 {
    public static void main(String[] args) {

        System.out.println("main starts");

        demo d1 = new demo();

        d1.showValue();

        Runnable task1 = () -> {
            System.out.println("task 1 starts");
            d1.increment();
            d1.showValue();
            System.out.println("task 1 ends");
        };

        Runnable task2 = () -> {
            System.out.println("task 2 starts");
            d1.decrement();
            d1.showValue();
            System.out.println("task 2 ends");
        };

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        t1.start();
        t2.start();

        System.out.println("main ends");

    }
}
