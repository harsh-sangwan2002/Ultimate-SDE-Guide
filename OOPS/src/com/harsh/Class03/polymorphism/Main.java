package com.harsh.Class03.polymorphism;

public class Main {

    static void main() {

        // Parent obj = new Child();
        // This is called as upcasting => Method called will depend on the object type
        Shapes shape = new Triangle();
        Circle circ = new Circle();
        Triangle tri = new Triangle();
        Square sq = new Square();

        shape.area();
        circ.area();
        tri.area();
        sq.area();

        // Dynamic method dispatch => It is a mechanism where the method to be called is determined at runtime based on the actual type of the object being referred to by the reference variable.
    }
}
