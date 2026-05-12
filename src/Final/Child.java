package Final;

public class Child extends Parent{
	
	Child(int f){
		super(f);
	}
	
	public static void main(String[] args) {
		Child c=new Child(10);
		System.out.println(c.a);
		System.out.println(c.b);
		System.out.println(c.c);
		System.out.println(c.d);
		System.out.println(c.f);
		System.out.println(Parent.a);
		c.demo();
		c.test();
		
		
	}

}
