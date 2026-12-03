package com.harsh.Class04.AccessModifiers;

import java.util.ArrayList;

public class A {

    private int num;
    String name;
    protected int[] arr;
    public ArrayList<Integer> list;

    public A() {
    }

    public A(int num, String name){
        this.num = num;
        this.name = name;
        this.arr = new int[num];
        this.list = new ArrayList<>();
    }

    public int getNum(){
        return this.num;
    }

    public void setNum(int num){
        this.num = num;
    }
}
