package org.jsp.is_a_relationship_Constructor_chaining;



public class Cat {
	public static void main(String[] args) {
		
		Animal cat=new Animal();
		

		System.out.println (" ");
		
		Animal cat1=new Animal(4);
		System.out.println(cat1.legs);
		
		System.out.println (" ");
		
		Animal cat2=new Animal("Cat",5);
		System.out.println(cat2.legs);
		
	}

}
