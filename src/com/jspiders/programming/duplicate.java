package com.jspiders.programming;
import java.util.Set;
import java.util.LinkedHashSet;
public class duplicate{

public static Set<Integer> test(int[] a){
    Set<Integer> s = new LinkedHashSet<Integer>();
    for (int i=0; i<=a.length-1; i++) {
        s.add(a[i]);
    }
    return s;
}
public static void main(String[] args) {
    int[] a = {10,20,30,40,10,20};
    System.out.println(test(a));
}
}
