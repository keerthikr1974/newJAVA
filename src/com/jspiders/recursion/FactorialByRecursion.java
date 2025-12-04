package com.jspiders.recursion;

public class FactorialByRecursion {
    public  static int test(int a){
        if (a<=1){
            return a;
        }
        return a*test(a-1);
    }
    public static void main(String[] args) {
        System.out.println(test(5));
    }
}
