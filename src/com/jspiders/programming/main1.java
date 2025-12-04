package com.jspiders.programming;
import java.util.Scanner;
public class main1 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        boolean flag = false;
        for (int i = 1; i <=n/2; i++){
            int sq = i*i;
            if (n==sq){
                System.out.println(i+" is the perfect square of "+n);
                flag = true;
            }
        }
        if (flag == false){
            System.out.println("there is no perfect square for "+n);
        }
    }
}
