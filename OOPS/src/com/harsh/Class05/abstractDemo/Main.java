package com.harsh.Class05.abstractDemo;

public class Main {

    static void main() {

        Son son = new Son(27);
        son.career("Doctor");
        son.partner("Jane",26);

        Parent daughter = new Daughter(26);
        daughter.career("Software Engineer");
        daughter.partner("John", 25);

        // This class is abstract and cannot be instantiated
//        Parent mom = new Parent(26);
        Parent.hello();
    }
}
