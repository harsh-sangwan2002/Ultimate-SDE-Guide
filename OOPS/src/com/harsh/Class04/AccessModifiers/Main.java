package com.harsh.Class04.AccessModifiers;

public class Main {

    static void main() {

//        A obj = new A(10, "Harsh");
        // Cannot access private member
//        System.out.println(obj.num);

//        System.out.println(obj.name);
//        System.out.println(obj.getNum());

        ObjectDemo obj = new ObjectDemo(10);
        ObjectDemo obj2 = new ObjectDemo(10);

        System.out.println(obj.hashCode());
        System.out.println(obj2.hashCode());

        if(obj.equals(obj2))
            System.out.println("Objects are same");

        else
            System.out.println("Objects are different");

        System.out.println(obj.getClass());
        System.out.println(obj.getClass().getName());
    }
}
