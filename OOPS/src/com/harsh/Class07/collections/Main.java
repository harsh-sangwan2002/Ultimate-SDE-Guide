package com.harsh.Class07.collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Main {

    static void main() {

//        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();
        list2.add(38);
        list2.add(78);;
        list2.add(55);
        list2.add(89);
        System.out.println(list2);

        List<Integer> list3 = new Vector<>();
        list3.add(45);
        list3.add(5);
        list3.add(15);
        list3.add(63);
        System.out.println(list3);
    }
}
