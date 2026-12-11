package com.harsh.Class06.exceptionHandling;

public class Main {

    // throws is used to declare that a method may throw an exception
    // throw is used to throw an exception explicitly
    static int divide(int a, int b) throws ArithmeticException{

        if(b==0)
            throw new ArithmeticException("Division by zero is not allowed.");

        return a/b;
    }

    static void main() throws MyException{

        int a = 10, b = 0;

        try {
            String name = "Harsh";
            throw new MyException(name);
        }
        catch(MyException e){
            System.out.println(e);
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
        catch(Exception e){
            System.out.println("Normal exception");
        }
        finally{
            System.out.println("This will always execute.");
        }
    }
}
