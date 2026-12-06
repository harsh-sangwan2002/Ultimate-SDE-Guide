package com.harsh.Class05.abstractDemo;

public class Daughter extends Parent{

    public Daughter(int age){
        super(age);
    }

    @Override
    void career(String name) {
        System.out.println("My career is " + name);
    }

    @Override
    void partner(String name, int age) {
        System.out.println("My partner name is " + name + " and age is " + age);
    }
}
