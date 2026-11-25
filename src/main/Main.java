package main;

public class Main {

	//Objects
	static Coil ka1 = new Coil("Relay1");
	
	public static void main(String[] args) {
		
		//test for the timer logic
		ka1.energize();
		System.out.println(ka1.currentTimeSet());
		ka1.setTimeSet(5);
		System.out.println(ka1.getTimeSet());
		ka1.runTimer();
		System.out.println(ka1.getTimeSet());
		
		
	}

}
