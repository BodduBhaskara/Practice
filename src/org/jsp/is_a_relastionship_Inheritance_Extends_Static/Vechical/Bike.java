package org.jsp.is_a_relastionship_Inheritance_Extends_Static.Vechical;

public class Bike extends Vechical{
	
	static int wheel=2;
	static int speed=100;
	
	public static void main(String[]args) {
		System.out.println("vehical"+wheel+speed+gas+capacity);
		
		model();
	}

	static {
		System.out.println("iam bike");
	}
}
