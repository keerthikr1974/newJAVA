package com.jspiders.recursion;

public class FibnocciByRecursion {
    public static int test(int a){
        if (a<=1){
            return a;
        }
        return test(a-1)+test(a-2);
    }
    public static void main(String[] args) {
        System.out.println(test(5));
    }
}
