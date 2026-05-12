package org.jsp.is_a_relationship_Constructor_chaining;

public class Mobile1 extends Device1{
	
	int rom;
	String brandName;
	
	Mobile1(int rom,String brandName,int ram){
		super(ram);
		this.rom=rom;
		
		this.brandName=brandName;
	}
	
	public static void main(String[] args) {
		Mobile1 mobile= new Mobile1(128,"lenovo",6);
		
		System.out.println(mobile.rom);
		System.out.println(mobile.ram);
		System.out.println(mobile.brandName);
	}

}
