package com.harsh.Class07.enumsExample;

public class Basic {

    enum Week implements A{
        Monday,
        Tuesday,
        Wednesday,
        Thursday,
        Friday,
        Saturday,
        Sunday;
        // these are enum constants
        // public, static and final
        // we cannot create child enums
        // type is Week

        // this is private
        // We don't want to create new objects because this is not the enum concept
        Week(){
            System.out.println("Constructor called for " + this);
        }

        void display(){
            System.out.println("Hi! I am display function");
        }

        @Override
        public void hello(){
            System.out.println("Hey! how are you?");
        }
    }

    static void main() {

        Week week;
        week = Week.Monday;
        week.hello();
        System.out.println(week.valueOf("Monday"));
//        System.out.println(week);
//        System.out.println(week.ordinal()); // Position of the enum constant

//        for(Week day : Week.values()){
//            System.out.println(day);
//        }
    }
}
