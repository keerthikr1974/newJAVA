
package com.jspiders.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class main1 {
    public static void main(String[] args) {
        System.out.println("main starts...");

        Runnable task1 = ()->
        {
            System.out.println("Running task");
        };

        ExecutorService es1 = Executors.newCachedThreadPool();

        for (int i = 1;i<=5;i++){
            es1.submit(task1);
        }

        es1.shutdown();

        System.out.println("main ends...");
        System.out.println();
    }
}
