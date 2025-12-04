package com.jspiders.twodimentionalarray;

public class identical {
    public static boolean test(int[][] a){
        for (int i =  0; i<a.length; i++){
            for (int j =0; j<a[i].length; j++){
                if (i==j && a[i][j]!=1){
                    return false;
                }
                if (i!=j && a[i][j]!=0){
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] a = {{1,0,0},{0,1,0},{0,0,1}};
        boolean res = test(a);
        if (res==true){
            System.out.println("identical matrix");
        }
        else{
            System.out.println("not identical matrix");
        }
    }
}
