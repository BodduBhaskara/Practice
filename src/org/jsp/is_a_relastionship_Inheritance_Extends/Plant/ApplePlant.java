package org.jsp.is_a_relastionship_Inheritance_Extends.Plant;

public class ApplePlant extends Plant{
	
	public static void main(String[] args) {
		ApplePlant plant=new ApplePlant();
		
		plant.behavior();
		plant.drink();
		
		System.out.println(plant.have);
	}
	

}
