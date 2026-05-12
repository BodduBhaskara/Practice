package org.p1.object;

public class produtofdigit {
	public static void main(String[]args) {
	int num=12345;
	int pro=1;
	
	
	while (num>0) {
		pro=pro*(num%10);
		num/=10;
		
	}
	System.out.println(pro);
	}

}
