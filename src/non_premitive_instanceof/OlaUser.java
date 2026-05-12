package non_premitive_instanceof;

import java.util.Scanner;

public class OlaUser {
	
	public static void main (String[]args ) {
		
		System.out.println("******* Welcome to Ola*******");
		Scanner sc=new Scanner(System.in);
		
		System.out.println("1.Mini \n2.Sedan");
		
		int ch=sc.nextInt();
		
		System.out.println("pikuplocation : ");
		
		String pl=sc.next();
		
		
		System.out.println("droplocation : ");
		
		String dl=sc.next();
		
		switch (ch) {
		
		case 1 :{
			Mini m= new Mini(pl,dl,"rahul",1234566789l,4.5,"shift","Ts12345",10);
			Booking b=new Booking();
			b.bookingdetails(m);
			
			break;		
			
			
		}
		case 2 :{
			Sedan s= new Sedan(pl,dl,"raju",5656565656l,4.5,"Innova","Ts97875",10);
			Booking b=new Booking();
			b.bookingdetails(s);
		}
		
		default : System.out.println("invalid input");
		
		}
		
		
		
		
		
	}

}
