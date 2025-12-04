package com.jspiders.collections.lists.linkedlist;

import java.util.LinkedList;

public class mainclass2 {
    public static void main(String[] args) {
        System.out.println("program starts...");

        LinkedList List = new LinkedList();
        List.add(10);
        List.add(20);
        List.add(30);
        List.add(40);
        List.add(50);
        List.add(60);
        List.add(70);

        System.out.println("the first element of linked list is : "+List.get(0));
        System.out.println("the number of elements in linked list (size) : "+List.size());
        System.out.println();

        while(List.isEmpty()==false){
            System.out.println(List.poll());
        }

        System.out.println();
        System.out.println("the number of elements in linked list (size) : "+List.size());



        System.out.println("program ends...");
    }
}

