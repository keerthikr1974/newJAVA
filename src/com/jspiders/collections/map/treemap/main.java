package com.jspiders.collections.map.treemap;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.TreeMap;

public class main {
    public static void main(String[] args) {
        System.out.println("program starts...");

        TreeMap<Integer,String> ht = new TreeMap<>();

        ht.put(1,"A");
        ht.put(2,"B");
        ht.put(3,"A");
        ht.put(4,"D");
        ht.put(5,null);
        ht.put(6,"F");
        ht.put(7,"G");

        System.out.println("Hashmap ->"+ht);


        System.out.println("program ends...");
    }
}
