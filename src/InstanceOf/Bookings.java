package InstanceOf;

public class Bookings {
	
	
	public static void bookingDetails(Vehical vehical) {
		
		
		System.out.println("****Bookings Status****");
		System.out.println("_____________________________");
		
		if (vehical instanceof Car ) {
			
			Car c= (Car) vehical;
			   
				System.out.println(c.Pickup);
				System.out.println(c.Drop);
				System.out.println(c.plateNum);
				System.out.println(c.seat);
			}
		
		
		else if (vehical instanceof bike) {
			
			bike b=(bike)vehical;
			
			
			System.out.println(b.Pickup);
			System.out.println(b.Drop);
			System.out.println(b.plateNum);
			System.out.println(b.seat);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
