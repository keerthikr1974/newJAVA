package com.jspiders.collections.map.linkedhashmap;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class main {
    public static void main(String[] args) {
        System.out.println("program starts...");

        LinkedHashMap<Integer,String> ht = new LinkedHashMap<>();

        ht.put(1,"A");
        ht.put(2,"B");
        ht.put(3,"A");
        ht.put(4,"D");
        ht.put(null,null);
        ht.put(6,"F");
        ht.put(7,"G");

        System.out.println("Hashmap ->"+ht);


        System.out.println("program ends...");
    }
}

