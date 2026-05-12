package Market_interface;

import java.util.Scanner;

public class Ola {
	
	public static void main(String[] args) {
		System.out.println("Welcome to Ola");
		System.out.println("__________________________________");
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("1.Mini \n2.Sedan");
		int ch=sc.nextInt();
		
		System.out.println("Pickup loaction");
		String pl=sc.next ();
		
		System.out.println("Drop loaction");
		String dl=sc.next ();
		
		
		switch (ch) {
		
		case 1 : {
		
			Mini m= new Mini(pl,dl,"Raju",12345);
			Bookings.bookings(m);
			break;
		}
		
		case 2 : {
			Sedan s= new Sedan(pl,dl,"rani",45678);
			Bookings.bookings(s);
		}
		default:System.out.println("not booked");
		}

	}
}