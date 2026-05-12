package org.jsp.is_a_relastionship_Inheritance_Extends.Vehical.Device;

public class Computer extends Device{
	
	public static void main(String[] args) {
		Computer com=new Computer();
		
		com.speed();
		
		System.out.println(com.ram);
		System.out.println(com.rom);
	}

}
