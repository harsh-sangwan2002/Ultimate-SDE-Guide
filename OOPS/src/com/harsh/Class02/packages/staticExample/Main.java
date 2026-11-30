package com.harsh.Class02.packages.staticExample;

public class Main {

    void fun2(){
        fun(); // We can access static methods from non-static methods
    }

    static void fun(){
        greeting(); // We cannot access non-static methods from static methods
    }

    static void greeting(){
        System.out.println("Greeting");
    }

    static void main() {

        Human harsh = new Human(20, "Harsh", 100000, true);
        System.out.println(harsh);
        System.out.println(Human.population);

        Human arvind = new Human(25, "Arvind", 120000, false);
        System.out.println(arvind);
        System.out.println(Human.population);

        greeting();
    }
}
