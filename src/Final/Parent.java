package Final;

public class Parent {
	
	final static int a=10;
	final int b=20;
	final int c;
	final static int d;
	final  int f;//we are using static means its getting error
	
	public final static void demo() {
		
		System.out.println("this is demo");
	}
	
	static {//static block
		 d=30;
		
	}

	{//non static block
		 c=10;
	}
	
	 Parent (int f){
		this.f=f;
	}
	 public  static void test() {
			
			System.out.println("this is test");
		}
	
}
