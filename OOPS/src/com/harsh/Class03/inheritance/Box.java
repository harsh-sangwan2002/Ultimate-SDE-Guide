package com.harsh.Class03.inheritance;

public class Box {

    double l;
    double w;
    double h;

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

    Box(Box o){
        this.l = o.l;
        this.w = o.w;
        this.h = o.h;
    }

    public void information(){
        System.out.println("Running the box.");
    }
}
