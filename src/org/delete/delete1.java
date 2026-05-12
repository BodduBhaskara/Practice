package org.delete;


	
	class Calculator {
	    // Method 1: Adds two integers
	    void add(int a, int b) {
	        System.out.println("Sum of two numbers: " + (a + b));
	    }

	    // Method 2: Adds three integers (overloaded)
	    void add(int a, int b, int c) {
	        System.out.println("Sum of three numbers: " + (a + b + c));
	    }

	    // Method 3: Adds two doubles (overloaded)
	    void add(double x, double y) {
	        System.out.println("Sum of two doubles: " + (x + y));
	    }
	}

	public class delete1 {
	    public static void main(String[] args) {
	        Calculator calc = new Calculator();
	        calc.add(5, 10);      // Calls add(int, int)
	        calc.add(5, 10, 15);  // Calls add(int, int, int)
	        calc.add(5.5, 10.5);  // Calls add(double, double)
	    }
	}



