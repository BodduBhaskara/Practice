package org.jsp.is_a_relationship_Constructor_chaining;

public class Mobile3 extends Device3  {
	Mobile3(int ram,int rom){
		super(ram,rom);
	}
	
	

	public static void main(String[] args) {
		Mobile3 device= new Mobile3(6,128);
		System.out.println(device.ram);
		System.out.println(device.rom);
	}
		

}
