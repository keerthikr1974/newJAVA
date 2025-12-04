package com.jspiders.lambdafunctions;
import java.util.function.*;

public class mainclass {
    public static void main(String[] args) {
        System.out.println("program starts...");

        Consumer<String> c1 = (String str)->{
            System.out.println(str);
        };
        c1.accept("hello");

        Supplier<String> s1 = ()->{
            return "hello";
        };
        s1.get();

        BiFunction<Integer,Integer,Integer> b1 = (Integer x, Integer y) -> {
            return x + y;
        };
        int res = b1.apply(1,2);
        System.out.println(res);

        System.out.println("program ends...");
    }
}
