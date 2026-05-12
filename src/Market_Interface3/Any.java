package Market_Interface3;

public class Any extends Sedan implements Cab {
	
	 static int an;
	
	 public Any(int a,int an) {
		super(a);
		this.an=an;
		// TODO Auto-generated constructor stub
	}

	
	
	void fare() {
		System.out.println("any cab Details");
	} 

}
