package com.harsh.Class02.packages.staticExample;

// Outside classes cannot be static

import java.util.Arrays;

public class InnerClass {

    static class Test{

        String name;

        public Test(String name){
            this.name = name;
        }

        @Override
        public String toString(){
            return "Test{"+"name='"+name+'\''+'}';
        }
    }

    static void main() {

        Test a = new Test("Harsh");
        Test b = new Test("Vinay");
        System.out.println(a);
        System.out.println(b);
        System.out.println(a.name);
        System.out.println(b.name);

        System.out.println(Arrays.toString(new int[]{1,2,3}));
    }
}
