package com.harsh.Class06.comparing;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    static void main() {

        Student harsh = new Student(12,98.5F);
        Student vinay = new Student(13,99.5F);
        Student rahul = new Student(14,97.5F);
        Student harshit = new Student(15,93.5F);
        Student sachin = new Student(16,99.3F);

        if(harsh.compareTo(sachin) > 0){
            System.out.println("Harsh has more marks");
        }
        else{
            System.out.println("Vinay has more marks");
        }

        Student[] students = {harsh, vinay, rahul, harshit, sachin};
        System.out.println(Arrays.toString(students));
//        Arrays.sort(students);
        Arrays.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return (int)(o2.marks-o1.marks);
            }
        });

        System.out.println(Arrays.toString(students));
    }
}
