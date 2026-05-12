package Multipule_inhertance_by_using_interface_and_implements;

public class Driver {
	
	
	
	public static void main(String[] args) {
		Child c=new Child();
		System.out.println("child properties");
		System.out.println("____________________________________");
		System.out.println(c.house);
		System.out.println(c.bike);
		System.out.println(c.car);
		System.out.println(c.flat);
		
		System.out.println("***********************************");
		System.out.println();
		System.out.println("child behavior");
		System.out.println("____________________________________");
		c.dancer();
		c.sleeping();
		c.shooting();
		c.fighter();
		
		
	}

}
