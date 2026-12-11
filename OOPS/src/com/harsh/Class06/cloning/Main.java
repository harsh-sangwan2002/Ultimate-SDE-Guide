package com.harsh.Class06.cloning;

import java.util.Arrays;

public class Main {

    static void main() throws CloneNotSupportedException {

        Human harsh = new Human(20, "Harsh");
        Human twin = (Human)harsh.clone();

        System.out.println(twin.age);
        System.out.println(twin.name);
        System.out.println(Arrays.toString(twin.arr));

        twin.arr[0] = 100;
        System.out.println(Arrays.toString(harsh.arr));
    }
}
