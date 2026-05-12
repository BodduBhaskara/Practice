package org.p1.object;

public class sumofdigits {	
	
	public static void main(String[] args) {
			int num = 123;
			int sum = 0;
			 
			 while (num>0)
			 {int Digit=num%10;
			 sum = sum+Digit;
				 num=num/10;
			 }
		System.out.println(sum);
	}
}

