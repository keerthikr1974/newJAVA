package com.jspiders.practise;

public class program1 {
    public static void main(String[] args) {
       int n= 153,sum=0,a=n,count=0,b=n;
       while(n>0){
           count++;
           n/=10;
       }
       while(a>0) {
           int p=1;
           for (int i = 1; i<=count; i++){
               p*=a%10;
           }
           sum+=p;
           a=a/10;
       }
       if (sum == b){
           System.out.println("armstrong");
       }
       else{
           System.out.println("not armstrong");
       }
    }
}
