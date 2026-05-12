package Array;

import java.util.Scanner;


public class non_static {
	
	
	
	public void array() {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter size: ");
		int size=sc.nextInt();
		
		int[]c=new int[size];
		
		System.out.println("Default valve ");
		for (int i=0;i<c.length;i++) {
			System.out.println(c[i]);
		}
		System.out.println("Enter the data of array");
		
		for (int i=0;i<c.length;i++) {
			 c[i]=sc.nextInt();
		}
		
		System.out.println("data of array ");
		
		int sum=0;
		
		for (int i=0;i<c.length;i++) {
			
			System.out.println( c[i]);
			 sum=sum+c[i];
			 System.out.println();
			 System.out.println("sum of Array ="+ sum);
			 System.out.println();
		}		
	}
	
	public static void main(String[] args) {
		non_static k=new non_static();
		k.array();
		
	}

}
