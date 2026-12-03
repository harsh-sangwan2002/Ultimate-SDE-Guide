package com.harsh.Class04.AccessModifiers;

public class ObjectDemo {

    int num;

    public ObjectDemo(int num){
        this.num = num;
    }

    // Return random integer value so we can identify the object whether it's same or not
    @Override
    public int hashCode() {
        return this.num;
    }

    @Override
    public String toString() {
        return "ObjectDemo [num=" + num + "]";
    }

    @Override
    public boolean equals(Object obj) {
        return this.num == ((ObjectDemo)obj).num;
    }

}
