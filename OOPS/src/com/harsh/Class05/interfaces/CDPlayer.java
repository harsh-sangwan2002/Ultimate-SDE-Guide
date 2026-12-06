package com.harsh.Class05.interfaces;

public class CDPlayer implements Media{

    @Override
    public void start() {
        System.out.println("I start CDPlayer like a normal car.");
    }

    @Override
    public void stop() {
        System.out.println("I stop CDPlayer like a normal car.");
    }
}
