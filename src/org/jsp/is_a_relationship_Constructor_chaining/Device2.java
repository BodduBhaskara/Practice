package org.jsp.is_a_relationship_Constructor_chaining;

public class Device2 {
	
	int rom;
	String brandName;
	int ram;
	
	Device2(String brandName){
		System.out.println("lenovo");
	}
	
	Device2(int ram,int rom,String brandName){
		this(brandName);
		this.ram=ram;
		this.rom=rom;
		
		System.out.println("read only memory read access memory");
	}
	
	

}
