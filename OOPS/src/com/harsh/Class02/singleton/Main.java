package com.harsh.Class02.singleton;

import com.harsh.Class04.AccessModifiers.A;

public class Main extends A{

    public Main(int num, String name){
        super(num, name);
    }

    static void main() {

        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        Singleton obj3 = Singleton.getInstance();

        System.out.println(obj1);
        System.out.println(obj1 == obj2);
        System.out.println(obj1 == obj3);

        Main obj = new Main(1, "Harsh");
        System.out.println(obj.arr);
        System.out.println(obj.list);
    }
}
