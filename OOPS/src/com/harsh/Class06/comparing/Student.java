package com.harsh.Class06.comparing;

public class Student implements Comparable<Student>{

    int rollNo;
    float marks;

    public Student(int rollNo, float marks){
        this.rollNo = rollNo;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student o){
        /*
        * diff == 0 ==> Both are equal
        * diff > 0 ==> this > o
        * diff < 0 ==> this < o
        * */
        return (int)(this.marks - o.marks);
    }

    @Override
    public String toString(){
        return this.rollNo + " " + this.marks;
    }
}
