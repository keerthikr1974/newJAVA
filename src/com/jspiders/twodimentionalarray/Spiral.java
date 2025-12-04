package com.jspiders.twodimentionalarray;

public class Spiral {
    public static void test(int a){
        if(a>100){
            return;
        }
        if (a%2==0) {
            System.out.print(" "+a);
        }
        test(a + 1);
    }
    public static void main(String[] args) {
           test(1);
    }
}
