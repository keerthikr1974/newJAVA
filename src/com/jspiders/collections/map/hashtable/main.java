package com.jspiders.collections.map.hashtable;

import java.util.Hashtable;

public class main {
    public static void main(String[] args) {
        System.out.println("program starts...");

        Hashtable<Integer,String> ht = new Hashtable<Integer,String>();

        ht.put(1,"A");
        ht.put(2,"B");
        ht.put(3,"A");
        ht.put(4,"D");
        ht.put(5,"E");
        ht.put(6,"F");
        ht.put(7,"G");

        System.out.println("Hashtable ->"+ht);


        System.out.println("program ends...");
    }
}
