package Market_Interface3;

public class Driver {
	public static void main(String[] args) {
		
		Cab c1=new Mini();
		Cab c2=new Sedan(1);
		Cab c3=new Any(2,20);
		 
		//checkCab(c1);
		//checkCab(c2);
		checkCab(c3);
		
		// Mini obj=(Mini)c1;
		//obj.fare();
	}
	
	 static void checkCab(Cab cab) {
		
	
		if (cab instanceof Mini ) {
			Mini obj=(Mini)cab ;
			obj.fare();
			System.out.println(obj.a);
			
			
		} else {
		
			if (cab instanceof Sedan ) {
				((Sedan) cab).fare();
				System.out.println(Sedan.a);
				System.out.println(Any.an);
		}
		
	}

	}
}