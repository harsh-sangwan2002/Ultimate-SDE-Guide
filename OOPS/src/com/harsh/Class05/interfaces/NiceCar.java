package com.harsh.Class05.interfaces;

public class NiceCar {

    private Engine engine;
    private Media player = new CDPlayer();

    public NiceCar(){
        this.engine = new PowerEngine();
    }

    public NiceCar(Engine engine){
        this.engine = engine;
    }

    public void start(){
        engine.start();
    }

    public void stop(){
        engine.stop();
    }

    public void accelerate(){
        engine.accelerate();
    }

    public void play(){
        player.start();
    }

    public void pause(){
        player.stop();
    }

    public void upgradeEngine(Engine engine){
        this.engine = engine;
    }
}
