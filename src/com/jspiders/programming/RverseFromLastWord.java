package com.jspiders.programming;

public class RverseFromLastWord {
    public static void main(String[] args) {
        String str = "java is an oop lang ";
        String rev = "";
        String[] s1 = str.split("");

        for(int i=s1.length-1;i>=0;i--) {
            String s2 = s1[i];
            for(int j=0;j<=s2.length()-1;j++) {
                rev+=s2.charAt(j);
            }
            rev+=" ";
        }
        System.out.println(rev);
    }
}

