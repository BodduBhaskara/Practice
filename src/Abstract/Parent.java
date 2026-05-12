package Abstract;

public abstract  class Parent {
	
	String name;
	
	Parent(String name){
		this.name=name;
	}
	
	abstract void test();
	
	public void car() {
		System.out.println("he knows deiving");
	}
	
	

}
