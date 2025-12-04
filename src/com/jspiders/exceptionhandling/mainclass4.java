package com.jspiders.exceptionhandling;
import java.util.Scanner;
public class mainclass4 {
    public static void test(int n1, int n2) throws IllegalArgumentException{

        if (n2 == 0){
            IllegalArgumentException i1 = new IllegalArgumentException("invalid input"+n2);
            throw i1;
        }

            int res = n1/n2;
            System.out.println("res : "+res);
    }

    public static void main(String[] args) {
        System.out.println("program starts...");

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first no");
        int n1 = sc.nextInt();
        System.out.println("enter the second no");
        int n2 = sc.nextInt();

        try {
            test(n1, n2);
        }
        catch(Exception e){
            e.printStackTrace();
        }


        System.out.println("program ends...");
    }
}


