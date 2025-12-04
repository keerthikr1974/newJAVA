package com.jspiders.collections.set.treeset;
import java.util.TreeSet;

public class main{
    public static void main(String[] args) {
        System.out.println("program starts...");

        TreeSet<String> set = new TreeSet<String>();
        set.add("A");
        set.add("D");
        set.add("C");
        set.add("F");
        set.add("G");
        set.add("B");
        set.add("E");
        set.add("H");
        set.add("F");

        System.out.println("the number of elements in TreeSet(collection) : "+ set.size());
        System.out.println();

        for(String value : set){
            System.out.println(value);
        }

        System.out.println("program ends...");
    }
}



