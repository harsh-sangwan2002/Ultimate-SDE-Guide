package com.harsh.Class01.introduction;

class A{

    public final int num = 10;

    A(){
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object is destroyed.");
    }
}
public class GC {

    static void main() {

        A obj = null;

        for(int i=0; i<1000000; i++)
            obj = new A();
    }
}
