package Abstract;

public class Drive {

	
	public static void main(String[] args) {
		Child c=new Child("rahul");
		c.test();
		c.car();
		System.out.println(c.name);
	}
}
