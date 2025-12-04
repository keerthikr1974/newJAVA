package com.jspiders.twodimentionalarray;

import java.util.Arrays;

public class main {
    public static int[][] test(int[][] a) {
        for (int i = 0; i<=a.length-1; i++){
            Arrays.sort(a[i]);
        }
        return a;
    }
    public static void main(String[] args) {
        int [][] a = {{20,50,10},{30,40},{50,60},{70,80},{90,100}};
        System.out.println(Arrays.deepToString(test(a)));
    }
}
