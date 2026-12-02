package com.harsh.Class03.inheritance;

public class Box {

    double l;
    double h;
    double w;

    Box(){
        this.l = -1;
        this.w = -1;
        this.h = -1;
    }

    // Cube
    Box(double side){
        this.l = side;
        this.w = side;
        this.h = side;
    }

    Box(double l, double w, double h){
        this.l = l;
        this.w = w;
        this.h = h;
    }

    Box(Box other){
        this.l = other.l;
        this.w = other.w;
        this.h = other.h;
    }

    static void greeting(){
        System.out.println("I am in Box class. Greetings!");
    }

    public void information(){
        System.out.println("Running the Box information");
    }
}
