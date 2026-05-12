package Array;

import java.util.Arrays;
import java.util.Scanner;

public class one {
 public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size of data: ");
		
		int size=sc.nextInt();
		
		double[] a =new double[size];
		
		System.out.println("Default valve ");
		for (int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		
		System.out.println("Enter the array element");
		
		for (int i=0;i<a.length;i++) {
			a[i]=sc.nextDouble();
		}
		System.out.println("Array Element");
		System.out.println(Arrays.toString(a));
			
		
	}
}
