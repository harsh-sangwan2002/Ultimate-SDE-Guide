package com.harsh.Class03.inheritance;

public class Main {

    static void main() {

        Box b1 = new Box();
        System.out.println(b1.l + " "+ b1.w + " " + b1.h);

//        Box b2 = new Box(b1);
//        System.out.println(b2.l + " "+ b2.w + " " + b2.h);
//
//        Box b3 = new Box(10, 20, 30);
//        System.out.println(b3.l + " "+ b3.w + " " + b3.h);
//
//        Box b4 = new Box(10);
//        System.out.println(b4.l + " "+ b4.w + " " + b4.h);
//
//        BoxWeight bw1 = new BoxWeight();
//        System.out.println(bw1.l + " "+ bw1.w + " " + bw1.h + " " + bw1.weight);

        BoxWeight bw2 = new BoxWeight(10, 20, 30, 40);
        System.out.println(bw2.l + " "+ bw2.w + " " + bw2.h + " " + bw2.weight);

        // The reference type determines what all members and methods can be accessed
        Box bw3 = new BoxWeight(10, 20, 30, 40);
        System.out.println(bw3.l + " "+ bw3.w + " " + bw3.h);

        BoxWeight bw4 = new Box();
        System.out.println(bw4.l + " "+ bw4.w + " " + bw4.h);
    }
}
