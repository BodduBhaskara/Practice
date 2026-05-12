package Market_interface;

public class Bookings {
	
	public static void bookings(Cab cab) {
		
		System.out.println("*************Bookiingconfirm********");
		
		
		if (cab instanceof Mini){
			
			Mini obj=(Mini)cab;
		
		System.out.println("***MINI***");
		System.out.println(obj.driverName);
		System.out.println(obj.ph);
		
		} else 
			
		if (cab instanceof Sedan) {
			
			Sedan obj=(Sedan)cab;
			
			System.out.println("***sedan***");
			
			System.out.println(obj.driverName);
			System.out.println(obj.ph);
			
		}
	}
}
