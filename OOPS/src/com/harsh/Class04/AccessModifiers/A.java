package com.harsh.Class04.AccessModifiers;

import java.util.ArrayList;

public class A {

    private int num;
    String name;
    protected int[] arr;
    public ArrayList<Integer> list;

    public A(int num, String name){
        this.num = num;
        this.name = name;
        this.arr = new int[num];
        this.list = new ArrayList<>();
    }

    public A() {
    }
}
