package com.jspiders.twodimentionalarray;

public class transpose {
    public static void main(String[] args) {
        int[][] a = {{10,20,30},{40,50,60},{70,80,90}};
        int[][] b = new int[a[0].length][a.length];
        for (int i = 0; i<a[0].length; i++){
            for (int j = 0; j<a.length; j++){
                b[i][j]=a[j][i];
            }
        }
        for (int[] i : b){
            for (int j : i){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
