package com.harsh.Class01.introduction;

import java.util.Arrays;

// Class is a name group of properties and functions
// A car can be a class. Using that class/template we can create multiple cars => BMW, Audi, Tesla, etc...
// Class is a blueprint/template for creating objects. Objects are instances of a class.
class Student{

    int rollNumber;
    String name;
    float marks;

    // We need to add the values for the properties. So we need one word to access the properties.
    // this keyword is used to access the properties of the class.
    Student(int rollNumber, String name, float marks){
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    Student(Student o){
        this.rollNumber = o.rollNumber;
        this.name = o.name;
        this.marks = o.marks;
    }

    Student(){
        this(0, "", 0.0f);
    }

    void greeting(){
        System.out.println("Hello, my name is: " + this.name);
    }
}

public class Main {

    static void main() {

        // Store 5 roll numbers
        int[] rollNumbers = new int[5];

        // Store 5 names
        String[] names = new String[5];

        // Store data of 5 students
        // new keyword dynamically allocates memory for the object
        Student[] students = new Student[5];
        System.out.println(Arrays.toString(students));

        // Constructor is a special function that is called when an object is created.
        Student harsh = new Student(1, "Harsh", 99.9f);
        System.out.println(harsh);
        System.out.println(harsh.rollNumber);
        System.out.println(harsh.name);
        System.out.println(harsh.marks);

        Student one = new Student();
        Student two = one;

        one.name = "Vinay";
        System.out.println(two.name);
    }
}
