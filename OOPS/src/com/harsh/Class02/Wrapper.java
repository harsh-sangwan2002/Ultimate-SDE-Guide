package com.harsh.Class02;

class A{

    final int num = 10;
    String name;

    public A(String name){
        this.name = name;
    }

    @Override
    public String toString(){
        return "Hello";
    }

//    @Override
//    protected void finalize() throws Throwable {
//        System.out.println("Object is being destroyed.");
//    }
}

public class Wrapper {

    static void main() {

        A a = new A("Harsh");
        System.out.println(a);
    }
}