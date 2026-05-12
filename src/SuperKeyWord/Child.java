package SuperKeyWord;

public class Child extends Parent {

	Child(int a, int b) {
		super(a, b);
		
	}
	
	public void dummy() {
		System.out.println(super.a);
		System.out.println(super.b);
	}
	
	
}
