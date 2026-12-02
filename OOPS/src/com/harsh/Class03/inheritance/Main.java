package com.harsh.Class03.inheritance;

public class Main {

    static void main() {

        Box box1 = new Box();
        System.out.println(box1.l);
        System.out.println(box1.w);
        System.out.println(box1.h);

        // Cannot access weight as it is not defined in Box class
//        System.out.println(box1.weight);

        Box box2 = new Box(4.6,9.9,7.2);
        System.out.println(box2.l);
        System.out.println(box2.w);
        System.out.println(box2.h);

        BoxWeight bw1 = new BoxWeight();
        System.out.println(bw1.weight);

        BoxWeight bw = new BoxWeight(2,3,4,8);
        System.out.println(bw.weight);
        // Can access properties of the parent class
        System.out.println(bw.h);

        Box box3 = new BoxWeight(2,3,4,8);
        System.out.println(box3.l);
        System.out.println(box3.h);
        System.out.println(box3.w);
        System.out.println(((BoxWeight) box3).weight);
        box3.greeting(); // Box class. Greetings!

        /* There are many variables in both parent and child classes. You are given access to variables that are in the reference-type i.e. BoxWeight hence
        * you should have access to weight variable. This also means you should be able to initialize them as well but how will you call the constructor of child class.*/
    }
}
