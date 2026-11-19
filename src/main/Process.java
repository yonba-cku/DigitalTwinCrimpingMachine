package main;

public class Process {
	
	Instrumentation instrument = new Instrumentation();
	
	//objects
	
	boolean camSwitch = instrument.selectorSwitch("s1", false); //main switch
	boolean footSwitch = instrument.footSwitch("s2", false); //footSwitch
	boolean emo1 = instrument.pushButton("s3", false); // Emergency Off Button
	boolean emo2 = instrument.pushButton("s4", false); // Emergency Off Button
	//pneumatic
	boolean sol1 = instrument.solenoidValve("sol1", false); //solenoid 1
	boolean sol2 = instrument.solenoidValve("sol2", false);	//solenoid 2
	boolean sol3 = instrument.solenoidValve("sol3", false);	//solenoid 3
	boolean sol4 = instrument.solenoidValve("sol4", false); //solenoid 4
	boolean sol5 = instrument.solenoidValve("sol5", false); //solenoid 5
	//hydraulic
	boolean sol6 = instrument.solenoidValve("sol6", false); //solenoid 6
	boolean sol7 = instrument.solenoidValve("sol7", false); //solenoid 7
	
	//variables
	
	int time, travel = 0;
	
	void energize() {
		camSwitch = true; 
		sol1 = true;
	}
	
	void deEnergize() {
		camSwitch = false;
	}
	
	void processControl() {
		
	}
	
	void pneumaticSequence() {
		if(sol1==true) {
			//if(sol)
		}else {
			System.out.println("Pneumatic is Off");
		}
	}
	
}
