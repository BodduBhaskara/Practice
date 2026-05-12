package non_premitive_instanceof;

public class Booking {
	
	public  void bookingdetails(Cab cab) {//generated method
		
		
		System.out.println("- - - - - - - - - - - - - - - - - - -");
		if (cab instanceof Mini) {
			
			Mini obj=(Mini)cab;// down casting the exting object
				
				System.out.println("****Booking details "+ obj.model+"****");
				System.out.println("pickuplocation :" + obj.pl);
				System.out.println("Droplocation :" + obj.dl);
				System.out.println("Driver :" + obj.driver);
				System.out.println("phone:"+ obj.ph);
				System.out.println("rating :" +obj.ratings);
				System.out.println("Model :"+ obj.model);
				System.out.println("NoPlate :"+ obj.carNO);
				System.out.println("cost:" + obj.cost +"/ km");
				
			
			
		}
		else if (cab instanceof Sedan) {
			
			Sedan obj=(Sedan)cab;// down casting the exting object
			
				System.out.println("****Booking details "+ obj.model+"****");	
				System.out.println("pickuplocation :" + obj.pl);
				System.out.println("Droplocation :" + obj.dl);
				System.out.println("Driver :" + obj.driver);
				System.out.println("phone:"+ obj.ph);
				System.out.println("rating :" +obj.ratings);
				System.out.println("Model :"+ obj.model);
				System.out.println("NoPlate :"+ obj.carNO);
				System.out.println("cost:" + obj.cost);
				
			
			
		}
	}

}
