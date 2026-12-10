package com.harsh.Class06.generics;

import java.util.List;

public class WildCardExample<T extends Number> {

    private T[] data;
    private int default_cap;
    private int size;

    public WildCardExample() {
        this.default_cap = 10;
        this.data = (T[]) new Object[this.default_cap];
        this.size = 0;
    }

    public void getList(List<? extends Number> list){
        // We can pass any list of numbers / subclass of number class to this method
    }

    public void add(T val){

        if(this.size == this.default_cap){

            T[] temp = (T[]) new Object[this.default_cap*2];

            for(int i=0; i<this.size; i++){
                temp[i] = this.data[i];
            }

            this.data = temp;
            this.default_cap *= 2;
        }
        this.data[this.size++] = val;
    }

    public void remove(int idx){

        T val = this.data[idx];

        for(int i=idx; i<this.size-1; i++){
            this.data[i] = this.data[i+1];
        }
        this.size--;
    }

    public T get(int idx){
        return this.data[idx];
    }

    public int size(){
        return this.size;
    }

    public boolean isEmpty(){
        return this.size == 0;
    }

    public void display(){
        for(int i=0; i<this.size; i++){
            System.out.print(this.data[i]+" ");
        }
        System.out.println();
    }

    public void set(int idx, T val){
        this.data[idx] = val;
    }

    public int getCapacity(){
        return this.default_cap;
    }

    static void main() {

        // Problem=> It can only store integers
        WildCardExample<Number> list = new WildCardExample<>();

        list.add(1);
        list.add(2);
        list.add(-10);
        list.add(-20);
        list.display();

        list.set(2, 100);
        list.display();

        list.remove(2);
        list.display();
        list.remove(0);
        list.display();
    }
}

