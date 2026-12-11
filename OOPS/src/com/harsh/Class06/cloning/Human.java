package com.harsh.Class06.cloning;

public class Human implements Cloneable{

    int age;
    String name;
    int[] arr;

    public Human(int age, String name){
        this.age = age;
        this.name = name;
        this.arr = new int[]{3,4,5,6,9,1};
    }

//    public Human(Human otherHuman){
//        this.age = otherHuman.age;
//        this.name = otherHuman.name;
//    }

    // Don't have to write lengthy code and is a faster way to clone an object
//    @Override
//    public Object clone() throws CloneNotSupportedException {
//        // this is shallow copy ==>
//        return super.clone();
//    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        // this is deep copy
        Human twin = (Human) super.clone();
        twin.arr = arr.clone();
        return twin;
    }
}
