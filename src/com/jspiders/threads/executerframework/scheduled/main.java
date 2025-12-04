package com.jspiders.threads.executerframework.scheduled;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class main {
    public static void main(String[] args) {

        System.out.println("main starts...");

        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println(cores);

        ScheduledExecutorService es1 = Executors.newScheduledThreadPool(cores);

        Runnable task1 = ()->
        {
            System.out.println("Running task1");
        };

        Runnable task2 = ()->
        {
            System.out.println("Running task2");
        };

        es1.scheduleAtFixedRate(task1,0,8, TimeUnit.SECONDS);
        es1.scheduleWithFixedDelay(task2,0,5,TimeUnit.SECONDS);



        System.out.println("main ends...");
        System.out.println();
    }
}

