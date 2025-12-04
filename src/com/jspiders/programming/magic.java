package com.jspiders.programming;

public class magic {
    public static void main(String[] args) {
        int n= 1234;
        int a = n;
        while(n>9){
            int sum = 0;
            while(n>0) {
                int rem = n % 10;
                sum = sum + rem;
                n=n/10;
            }
            n=sum;
            }
            if(n==1){
                System.out.println(a+" : is a magic no");
            }
            else{
                System.out.println(a+" : is not a magic no");
        }
    }
}

