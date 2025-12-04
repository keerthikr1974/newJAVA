package com.jspiders.programming;

public class main {
    public static void main(String[] args) {
        int n = 15;
        int sq = n*n;
        boolean res = true;
        while(n>0){
            if (n%10 != sq%10){
                n = n/10;
                sq = sq/10;
                res = false;
                break;
            }
            else{
                n = n/10;
                sq = sq/10;
            }
        }
        if (res == true){
            System.out.println("given no is a automorphic no");
        }
        else{
            System.out.println("given no is not a automorphic no");
        }

    }
}
