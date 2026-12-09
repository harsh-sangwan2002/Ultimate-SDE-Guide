package com.harsh.Class05.interfaces.extendDemo;

public class Main implements B{

    @Override
    public void greet(){
        System.out.println("I am B's greet method.");
    }

    @Override
    public void fun(){
        System.out.println("I am A's fun method.");
    }

    static void main() {

        Main obj = new Main();
        obj.greet();
        obj.fun();
    }
}
