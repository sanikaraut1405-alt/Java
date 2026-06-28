package com.Sanika;

public class Methods {
    
    // Simple method without parameters
    public void siri() {
        System.out.println("Hey How Are You?");
    }

    // Method with parameters
    public static void add(int a, int b) {
        System.out.println(a + b);
    }

    // Method with return type
    static int square(int n) {
        return n * n;
    }

    // Method to check even or odd
    public void checkEvenOdd(int n) {
        if (n % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }

    public static void main(String[] args) {
        
        Methods obj = new Methods();
        
        // Calling non-static methods using object
        obj.siri();
        obj.siri();
        
        // Calling static method directly or via class name
        add(12, 15); // Arguments
        System.out.println(square(5));
        
        // Correct way: checkEvenOdd is non-static, so call with object
        obj.checkEvenOdd(8);
    }
}
