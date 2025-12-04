package com.jspiders.collections.set.hashset;

import java.util.HashSet;

public class main{
    public static void main(String[] args) {
        System.out.println("program starts...");

        HashSet<Integer> set = new HashSet<Integer>();
        set.add(10);
        set.add(20);
        set.add(35);
        set.add(40);
        set.add(55);
        set.add(60);
        set.add(70);
        set.add(null);

        System.out.println("the number of elements in list(collection) : "+ set.size());
        System.out.println();

        for(Integer value : set){
            if (value != null && value%2 == 0){
                System.out.println(value);
            }
        }

        System.out.println("program ends...");
    }
}

