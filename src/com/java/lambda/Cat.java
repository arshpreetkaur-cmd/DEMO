package com.java.lambda;

import org.w3c.dom.css.Rect;

import java.util.function.Consumer;
import java.util.function.Function;

//public class Cat{
//    public static void main(String[] args) {
//        Function<String, Integer> f = (String s) -> {
//            return s.length();
//        };
//        System.out.println(f.apply("ramesh"));
//    }
//}

public class Cat {
    public static void main(String[] args) {
        Consumer<String> function = (String s) -> {
            System.out.println(s);
        };
        function.accept("Meow");

    }
}
