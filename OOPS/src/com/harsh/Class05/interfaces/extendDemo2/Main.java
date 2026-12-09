package com.harsh.Class05.interfaces.extendDemo2;

public class Main implements A,B {

    @Override
    public void greet(){
        System.out.println("I am greet method.");
    }

    @Override
    public void fun(){
        System.out.println("I am fun method.");
    }

    static void main() {

        Main obj = new Main();
        obj.greet();
        obj.fun();
    }
}
