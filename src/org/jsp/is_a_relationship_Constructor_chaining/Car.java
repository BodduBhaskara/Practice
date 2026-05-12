package org.jsp.is_a_relationship_Constructor_chaining;

public class Car extends Vechical {
	
	String brandName;
	
	Car(String brandName,int wheel){
		super(wheel);
		this.brandName=brandName;
	}
	
	public static void main (String[]args) {
		Car car=new Car("Audi",4);
		System.out.println(car.brandName);
		System.out.println(car.wheel);
	}

}
