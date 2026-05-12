package org.jsp.is_a_relastionship_Inheritance_Extends.Vehical;

public class Vehical {
	
	 int wheels;
	 static int engine =220;
	
	 Vehical(int wheels){
		 this.wheels=wheels;
		 
	 }
	
	 public static void main(String[] args) {
		 Vehical v=new Vehical(1);
		System.out.println(Vehical.engine);
	}

}
