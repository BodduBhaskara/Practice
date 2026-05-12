package org.delete;


	
	public class Box {
	    int length, breadth, height;

	    // Constructor with no parameters (no-arg constructor)
	    public Box() {
	        this(10, 10, 10); // Calls the three-parameter constructor (constructor chaining)
	        System.out.println("Default constructor called");
	    }

	    // Constructor with one parameter (for a cube)
	    public Box(int side) {
	        this(side, side, side); // Calls the three-parameter constructor
	        System.out.println("Cube constructor called");
	    }

	    // Constructor with two parameters
	    public Box(int length, int breadth) {
	        this(length, breadth, 5); // Calls the three-parameter constructor with a default height
	        System.out.println("Rectangle constructor called");
	    }
	    
	    // Constructor with three parameters
	    public Box(int length, int breadth, int height) {
	        this.length = length;
	        this.breadth = breadth;
	        this.height = height;
	        System.out.println("Parameterized constructor called with " + length + ", " + breadth + ", " + height);
	    }

	    public void display() {
	        System.out.println("Box dimensions: " + length + "x" + breadth + "x" + height);
	    }

	    public static void main(String[] args) {
	        Box b1 = new Box();               // Calls default constructor
	        Box b2 = new Box(20);             // Calls one-parameter constructor
	        Box b3 = new Box(10, 15);         // Calls two-parameter constructor
	        Box b4 = new Box(5, 10, 20);      // Calls three-parameter constructor
	        b2.display();
	    
	    }
	    
	}
