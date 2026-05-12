package Market_interface;

public class Sedan implements Cab {
	
	String pl;
	String dl;
	String driverName;
	int ph;
	 
	Sedan(String pl,String dl,String driverName,int ph){
		this.pl=pl;
		this.dl=dl;
		this.driverName=driverName;
		this.ph=ph;
	}
}
