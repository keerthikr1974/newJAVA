package com.jspiders.threads.synchronised;

import java.util.ArrayList;

public class main1 {
    public static void main(String[] args) {
        System.out.println("program starts");

        ArrayList<Integer> a1 = new ArrayList<Integer>();
        System.out.println("size : "+a1.size());

        Runnable r1 = () ->{
            synchronized(a1) {
                for (int i =1;i<=100;i++){
                    a1.add(i);
                }
            }
            System.out.println("size : "+a1.size());
        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r1);

        t1.start();
        t2.start();

        System.out.println("program ends...");
    }
}
