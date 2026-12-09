package com.harsh.Class05.interfaces;

public class CDPlayer implements Media{

    @Override
    public void start() {
        System.out.println("I started CDPlayer like a normal car.");
    }

    @Override
    public void stop() {
        System.out.println("I stopped CDPlayer like a normal car.");
    }
}
