package com.jspiders.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class main3 {
    public static void main(String[] args) {

        System.out.println("main starts...");

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println(cores);

        ExecutorService es1 = Executors.newScheduledThreadPool(cores);

        Runnable task1 = ()->
        {
            System.out.println("Running task");
        };

        for (int i = 1;i<=5;i++){
            es1.submit(task1);
        }

        es1.shutdown();

        System.out.println("main ends...");
        System.out.println();
    }
}
