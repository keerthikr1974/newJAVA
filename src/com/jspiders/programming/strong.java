package com.jspiders.programming;

public class strong {
    public static void main(String[] args) {
        int n= 145;
        int a = n;
        int sum = 0;
        while(a>0){
            int fact = 1;
            int rem = a%10;
            for (int i =rem; i>0; i--){
                fact = fact*i;
            }
            sum = fact+sum;
            a=a/10;
        }
        if(n==sum){
            System.out.println("strong");
        }
        else{
            System.out.println("not a strong");
        }
    }
}
