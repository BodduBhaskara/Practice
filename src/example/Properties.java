package example;

public class Properties {
	
	public static void pro(Parent p) {
		
		if (p instanceof Boy) {
			Boy b=(Boy)p;
			System.out.println(b.house);
			b.dancer();
		} else {
			if (p instanceof Girl) {
				Girl g=(Girl)p;
				System.out.println(g.house);
				g.dancer();
			
		}
	}
	}
}
