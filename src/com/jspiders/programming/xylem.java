package com.jspiders.programming;
import java.util.Scanner;
public class xylem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int a = sc.nextInt();
        int outer = 0;
        outer = outer +a%10;
        int inner = 0;
        while(a>9){
           inner  = inner + a%10;
        }
    }
}
