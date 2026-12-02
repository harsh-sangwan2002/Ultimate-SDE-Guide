package com.harsh.Class03.inheritance;

public class BoxWeight extends Box{

    double weight;

    BoxWeight(){
        super();
        this.weight = -1;
    }

    BoxWeight(double side, double weight){
        super(side);
        this.weight = weight;
    }

    BoxWeight(double l, double w, double h, double weight){
        // Calling parent class constructor and initializing them
        super(l, w, h);
        this.weight = weight;
    }

    BoxWeight(BoxWeight other){
        super(other);
        this.weight = other.weight;
    }

//    @Override => Cannot be used here as it is a static method
    static void greeting(){
        System.out.println("I am in BoxWeight class. Greetings!");
    }

    public void information(){
        System.out.println("Running the BoxWeight information");
    }
}
