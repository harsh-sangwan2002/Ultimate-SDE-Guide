package com.harsh.Class01.introduction;

public class WrapperClass {

    static void swap(int a, int b){

        int c = a;
        a = b;
        b = c;
    }

    static void main() {

//        int a = 10, b = 20;
//        // Everything in Java is pass by value
//        swap(a, b);
//        System.out.println(a+" "+b);

        // Object of type Integer
        // It is a final wrapper class hence immutable
        Integer a = 10, b = 20;
        swap(a,b);
        System.out.println(a+" "+b);
    }
}
