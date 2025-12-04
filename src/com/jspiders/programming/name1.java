package com.jspiders.programming;

class name1{
    public static void main(String[] args) {
        int n = 7;
        for (int i = 1; i <= n ; i++) {
            for (int j = 1; j<=n/2+1 ; j++) {
                if (j==1||i+j==(n/2)+2||i-j==n/2) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print("  ");

            for (int j = 1; j<=n ; j++) {
                if (j==1||i==1||i==n||i==n/2+1) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print("  ");

            for (int j = 1; j<=n ; j++) {
                if (j==1||i==1||i==n||i==n/2+1) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print("  ");

            for (int j = 1; j<=n/2+1 ; j++) {
                if (i==1&&j==n/2+1) {
                    System.out.print("   ");
                }
                else if (j==1||(i==1&&j<n/2+1)||(j<n/2+1&&i==n/2+1)||i-j==n/2||(j==n/2+1&&i<n/2+1)) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print("  ");

            for (int j=1; j<=n; j++) {
                if (i==1||j==n/2+1) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print("  ");

            for (int j=1; j<=n; j++) {
                if (j==1||j==n||i==n/2+1) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print("  ");

            for (int j=1; j<=n; j++) {
                if (i==1||j==n/2+1||i==n) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print(" ");

            for (int j=1; j<=n; j++) {
                if (i==n&&j==n/2+1) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }

            for (int j = 1; j<=n/2+1 ; j++) {
                if (j==1||i+j==(n/2)+2||i-j==n/2) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print(" ");

            for (int j=1; j<=n; j++) {
                if (i==n&&j==n/2+1) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }

            for (int j = 1; j<=n/2+1 ; j++) {
                if (i==1&&j==n/2+1) {
                    System.out.print("   ");
                }
                else if (j==1||(i==1&&j<n/2+1)||(j<n/2+1&&i==n/2+1)||i-j==n/2||(j==n/2+1&&i<n/2+1)) {
                    System.out.print(" * ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.print(" ");

            for (int j=1; j<=n; j++) {
                if (i==n&&j==n/2+1) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
