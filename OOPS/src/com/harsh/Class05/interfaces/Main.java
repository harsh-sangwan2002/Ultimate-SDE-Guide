package com.harsh.Class05.interfaces;

public class Main{

    static void main() {

//        Car car = new Car();
//        Engine car = new Car();

//        car.start();
//        car.accelerate();
//        car.brake();

        Media carMedia = new CDPlayer();
        carMedia.start();
        carMedia.stop();

        NiceCar car = new NiceCar();
        car.start();
        car.upgradeEngine(new PowerEngine());
        car.play();
        car.pause();
        car.stop();
    }
}
