package com.jspiders.exceptionhandling;
import java.util.Scanner;
public class mainclass {
    public static void test(int n1, int n2){
        try{
            int res = n1/n2;
            System.out.println("res : "+res);
        }
        catch (ArithmeticException ae){
            System.out.println("Arithmetic Exception occured");
            ae.printStackTrace();
        }
    }

    public static void main(String[] args) {
        System.out.println("program starts...");

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first no");
        int n1 = sc.nextInt();
        System.out.println("enter the second no");
        int n2 = sc.nextInt();

        test(n1,n2);


        System.out.println("program ends...");
    }
}
