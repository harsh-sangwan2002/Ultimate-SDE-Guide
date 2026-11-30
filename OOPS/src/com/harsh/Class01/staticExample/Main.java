package com.harsh.Class01.staticExample;

public class Main {

    void greeting(){
        System.out.println("Greeting non-static method");
    }

    static void main() {

        Human kunal = new Human(20, "Kunal", 100000, false);
        Human harsh = new Human(25, "Harsh", 150000, true);
        System.out.println(Human.population);

//        Cannot access non-static method greeting() from static context. It can only access static data members & methods.
        Main main = new Main();
        main.greeting();
    }
}
