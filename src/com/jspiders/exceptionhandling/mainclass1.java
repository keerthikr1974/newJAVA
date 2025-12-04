package com.jspiders.exceptionhandling;
import java.util.Scanner;
public class mainclass1 {
    public static void test(int n1, int n2){

        int[] a1 ={10,20,30,40,50,60,70,80,90,100};

        try{
            int res = n1/n2;
            System.out.println("res : "+res);
            System.out.println("array element at index : "+a1[res]);
        }
        catch (ArithmeticException ae){
            System.out.println("Arithmetic Exception occured");
            ae.printStackTrace();
        }
        catch (ArrayIndexOutOfBoundsException ae1){
            System.out.println("ArrayIndexOutOfBoundsException occured");
            ae1.printStackTrace();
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
