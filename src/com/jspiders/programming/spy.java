package com.jspiders.programming;
import java.util.Scanner;
public class spy{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int a = sc.nextInt();
        int product = 1;
        int sum = 0;
        while(a>0){
            product = product*(a%10);
            sum = sum + a%10;
            a=a/10;
        }
        System.out.println("the sum is "+sum);
        System.out.println("the product is "+product);

        if (sum == product) {
            System.out.println("the given no is a spy no");
        }
        else{
            System.out.println("the given no not a spy no");
        }
    }
}
