package com.harsh.Class03.inheritance;

public class BoxPrice extends BoxWeight{

    double cost;

    BoxPrice(){
        this.cost = -1;
    }

    BoxPrice(double cost){
        this.cost = cost;
    }

    BoxPrice(double l, double h, double w, double weight, double cost){
        super(l,h,w,weight);
        this.cost = cost;
    }

    BoxPrice(double side, double weight, double cost){
        super(side,weight);
        this.cost = cost;
    }
}
