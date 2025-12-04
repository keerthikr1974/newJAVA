package com.jspiders.collections.set.linkedhashset;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class main{
    public static void main(String[] args) {
        System.out.println("program starts...");

        LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
        set.add(10);
        set.add(20);
        set.add(35);
        set.add(40);
        set.add(55);
        set.add(60);
        set.add(70);
        set.add(null);

        System.out.println("the number of elements in linkedHashset(collection) : "+ set.size());
        System.out.println();

        for(Integer value : set){
                System.out.println(value);
        }

        System.out.println("program ends...");
    }
}


