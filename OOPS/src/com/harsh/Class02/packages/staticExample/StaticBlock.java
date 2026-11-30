package com.harsh.Class02.packages.staticExample;

public class StaticBlock {

    static int a = 4;
    static int b;

    static{
        System.out.println("I am static block");
        b = a*5;
    }

    static void main() {

        StaticBlock obj = new StaticBlock();
        System.out.println(StaticBlock.a+" "+StaticBlock.b);

        StaticBlock.b += 3;
        System.out.println(StaticBlock.a+" "+StaticBlock.b);
    }
}
