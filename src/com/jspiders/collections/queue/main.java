package com.jspiders.collections.queue;

import java.util.PriorityQueue;

public class main {
    public static void main(String[] args) {
        System.out.println("program starts...");

        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        pq.add(0);
        pq.add(10);
        pq.add(60);
        pq.add(30);
        pq.add(30);
        pq.add(40);
        pq.add(50);

        //without poll()
        System.out.println("without poll()");
        System.out.println(pq);
        System.out.println();

        //with poll()
        System.out.println("with poll()");
        while (pq.isEmpty() == false){
            System.out.println(pq.poll());
        }

        System.out.println("program ends...");
    }
}
