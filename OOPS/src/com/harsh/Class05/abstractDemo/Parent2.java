package com.harsh.Class05.abstractDemo;

public abstract class Parent2 {

    static int age;
    final int VALUE;

    public Parent2(int age){
        Parent2.age = age;
        VALUE = 32456789;
    }

    abstract void career(String name);
    abstract void partner(String name, int age);

    static void hello(){
        System.out.println("I am saying hello.");
    }
    void normalMethod(){
        System.out.println("This is a normal method.");
    }
}
