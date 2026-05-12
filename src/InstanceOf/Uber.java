package InstanceOf;
import java.util.Scanner;


public class Uber {
	
	public static void main(String[] args) {
		System.out.println("*** welcome to UBER**");
		
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("1.bike \n2 Car");
		int ch=sc.nextInt();
		
		System.out.println("Pickup :" );
		String pl=sc.next();
		
		System.out.println("Drop :");
		String dl=sc.next();
		
		switch(ch){
		
		case 1:{
			bike b=new bike(pl,dl,2,"AP1234 45");
			Bookings.bookingDetails(b);
			break;
		}
			
		case 2:{
			Car c=new Car(pl,dl,4,"TS66634 225");
			Bookings.bookingDetails(c);
			break;
		}
			
		default :System.out.println("invalid details ");
			
		}
		
		
		
	}

}
