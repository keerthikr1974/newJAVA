package com.jspiders.programming;
import java.util.Scanner;
public class main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        int a = n+1;
        boolean flag = false;
        for (int i = 1; i <=a/2; i++){
            int sq = i*i;
            if (a==sq){
                System.out.println("the given no is a sunny no");
                flag = true;
            }
        }
        if (flag == false){
            System.out.println("the given no is a sunny no");
        }
    }
}

