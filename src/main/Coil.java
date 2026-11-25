package main;

import java.util.Random;

public class Coil {
	
	Random random = new Random();
	
	//variables
	private boolean energized = false;
	private String tagId;
	//private int sTime;
	private double startTime, timeSet;
	
	//Method
	
	public Coil(String tagId) {
		this.tagId = tagId;
	}
	
	public void energize() {
		startTime = System.currentTimeMillis();
		energized = true;
	}
	
	public void deEnergize() {
		energized = false;
	}
	
	public boolean isEnergzized() {
		return energized;
	}
	
	public String getTagName() {
		return tagId;
	}
	
	public void setTimeSet(double timeSet) {
		this.timeSet = timeSet;
	}
	
	public double getTimeSet() {
		return timeSet;
	}

	public double currentTimeSet() {
		return startTime;
	}
	
	public void runTimer() { //this suppose to run the timer based on set time
		double setTime = getTimeSet();
		setTime *= 1000; //multiplying the input time to convert to millis later on
		timeSet = startTime + setTime ;
	}
 
}
