package com.harsh.Class02.packages.staticExample;

public class Human {

    int age;
    String name;
    long salary;
    boolean isMarried;
    static int population;

    static void message(){
        // We cannot use this keyword inside a static method
//        System.out.println(this.age);
    }
    public Human(int age, String name, long salary, boolean isMarried){
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.isMarried = isMarried;
        Human.population++;
    }
}
