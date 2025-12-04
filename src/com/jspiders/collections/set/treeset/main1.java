package com.jspiders.collections.set.treeset;
import java.util.Comparator;
import java.util.TreeSet;

class desc implements Comparator<String>{
    @Override
    public int compare(String s1, String s2){
        int res = s2.compareTo(s1);
        return res;
    }
}
public class main1 {
    public static void main(String[] args) {
        System.out.println("program starts...");

        desc d1 = new desc();
        TreeSet<String> set = new TreeSet<String>(d1);//to sort in descending order we are passing d1
        set.add("A");
        set.add("D");
        set.add("C");
        set.add("F");
        set.add("G");
        set.add("B");
        set.add("E");
        set.add("H");
        set.add("F");

        System.out.println("the number of elements in TreeSet(collection) : "+ set.size());
        System.out.println();

        for(String value : set){
            System.out.println(value);
        }

        System.out.println("program ends...");
    }
}




