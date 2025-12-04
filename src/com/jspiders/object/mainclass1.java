package com.jspiders.object;
class demo extends Object{
    @Override
    public int hashCode(){
        int v1 =100;
        return v1;
    }

    @Override
    public String toString(){
        String s1 = "hello";
        return s1;
    }

    @Override
    public boolean equals(Object o){
        return true;
    }
}
public class mainclass1 {
    public static void main(String[] args) {
        System.out.println("program starts...");

        demo d1 = new demo();
        int h1 = d1.hashCode();
        String s1 = d1.toString();
        boolean b1 = d1.equals(d1);

        System.out.println("h1 : "+h1);
        System.out.println("s1 : "+s1);
        System.out.println("b1 : "+b1);

        System.out.println("program ends...");
    }
}
