package com.jspiders.programming;

public class happy {
    public static void main(String[] args) {
        int n= 19;
        while(true){
            int sum = 0;
            while(n>0) {
                int rem = n % 10;
                sum = sum + rem * rem;
                n=n/10;
            }
            n=sum;
            if(sum==1){
                System.out.println("the no is happy no");
                break;
            }
            else if(sum==4){
                System.out.println("the no is not a happy no");
                break;
            }
        }
    }
}
