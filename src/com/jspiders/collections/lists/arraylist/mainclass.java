package com.jspiders.collections.lists.arraylist;

import java.util.ArrayList;

public class mainclass {
    public static void main(String[] args) {
        System.out.println("program starts...");

        ArrayList<Integer> a1 = new ArrayList<Integer>();
        a1.add(10);
        a1.add(20);
        a1.add(30);
        a1.add(40);
        a1.add(50);
        a1.add(60);
        a1.add(70);

        System.out.println("the first element of array list is : "+a1.get(0));
        System.out.println("the number of elements in list(collection) : "+a1.size());
        System.out.println();

        int ub = a1.size();

        for (int i=0; i<ub; i++){
            System.out.println(a1.get(i));
        }

        System.out.println("program ends...");
    }
}
