package org.jsp.is_a_relationship_Constructor_chaining;

public class Animal {
	
	int legs;
	String name;
	
	Animal(){
		System.out.println("iam cat");
	}
	
	Animal(int legs){
		this();
		this.legs=legs;
		System.out.println("i have 4 legs");
	}

	Animal(String name, int legs){
		this(legs);
		
		System.out.println("iam cat");
	}
}
