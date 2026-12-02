package com.harsh.Class04.AccessModifiers;

public class Main {

    static void main() {

        A obj = new A(10, "Harsh");
        // Cannot access private member
//        System.out.println(obj.num);

        System.out.println(obj.name);
    }
}
