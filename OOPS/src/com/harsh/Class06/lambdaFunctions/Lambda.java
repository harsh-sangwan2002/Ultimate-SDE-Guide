package com.harsh.Class06.lambdaFunctions;

import java.util.ArrayList;
import java.util.function.Consumer;

public class Lambda {

    // One line functions => In-line functions
    int sum(int a, int b){
        return a+b;
    }

    private int operate(int a, int b, Operation op){
        return op.operation(a, b);
    }

    static void main() {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<5; i++)
            list.add(i+1);
        list.forEach((Integer i) -> System.out.println(i*2));

        Consumer<Integer> consumer = (Integer i) -> System.out.println(i);
        list.forEach(consumer);

        Operation sum = (int a, int b) -> a+b;
        Operation sub = (int a, int b) -> a-b;
        Operation mul = (int a, int b) -> a*b;
        Operation div = (int a, int b) -> a/b;

        Lambda lambda = new Lambda();
        System.out.println(lambda.operate(10, 5, sum));
        System.out.println(lambda.operate(10, 5, sub));
        System.out.println(lambda.operate(10, 5, mul));
        System.out.println(lambda.operate(10, 5, div));
    }
}

interface Operation{

    int operation(int a, int b);
}