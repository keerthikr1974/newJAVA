package com.jspiders.threads.overcomedeadlock;

public class main {
    public static void main(String[] args) {
        System.out.println("main starts...");

        String s1 = "hello";
        String s2 = "world";

        Runnable r1 = ()->{
            System.out.println("thread-1 starts");
            System.out.println("thread-1 waiting to lock s1");
            synchronized (s1){
                System.out.println("thread-1 locked s1");
                System.out.println("thread-1 -> s1 : "+s1);
                System.out.println("thread-1 waiting to lock s2");
                try{
                    System.out.println("thread-1 paused the execution");
                    s1.wait(2000);
                    System.out.println("thread-1 resumed the execution");
                }
                catch (InterruptedException e){
                    throw new RuntimeException(e);
                }
                synchronized (s2){
                    System.out.println("thread-1 locked s2");
                    System.out.println("thread-1 -> s2 : "+s2);
                    System.out.println("thread-1 unlocks s2");
                }
                System.out.println("thread-1 unlocks s1");
            }
            System.out.println("thread 1 ends");
        };

        Runnable r2 = ()->{
            System.out.println("thread-2 starts");
            System.out.println("thread-2 waiting to lock s2");
            synchronized (s2){
                System.out.println("thread-2 locked s2");
                System.out.println("thread-2 -> s2 : "+s2);
                System.out.println("thread-2 waiting to lock s1");

                synchronized (s1){
                    System.out.println("thread-2 locked s1");
                    System.out.println("thread-2 -> s1 : "+s1);
                    System.out.println("thread-2 unlocks s1");
                    s1.notify();
                    System.out.println("Thread-2 notifies Thread-1");
                }
                System.out.println("thread-2 unlocks s2");
            }
            System.out.println("thread 2 ends");
        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();

        System.out.println("main ends..");
    }
}

