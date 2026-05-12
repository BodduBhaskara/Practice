package org.jsp.is_a_relastionship_Inheritance_Extends.KeypadMobile;

public class Touchphone extends KeypadMobile {
	
	
	public static void main(String[] args) {
		Touchphone phone= new Touchphone();
		
		System.out.println(phone.keys);
		System.out.println(phone.model);
		
		phone.call();
	}

}
