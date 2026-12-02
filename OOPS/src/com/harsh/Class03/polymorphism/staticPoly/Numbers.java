package com.harsh.Class03.polymorphism.staticPoly;

public class Numbers {

    public double sum(double a, int b){
        return a+b;
    }

    // Must differ in terms of order or type of arguments
//    public String sum(double a, int b){
//        return a+" "+b;
//    }

    public int sum(int a, int b, int c){
        return a+b+c;
    }

    static void main() {

        Numbers num = new Numbers();
        System.out.println(num.sum(10, 20));
        System.out.println(num.sum(10, 20, 30));
    }
}
