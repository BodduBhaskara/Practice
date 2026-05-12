package Recurstion_exam;

public class Example {
	public static void main(String[] args) {
		
		int num=28;
		int i=1;
		int sum=0;
		while(i<=num/2) {
			if (num%i==0) {
			sum=sum+i;	
		}
		i++;
		
	}
		System.out.println(sum);
	}
}