package com.codegnan.oop.interfaces;

public class Slavia implements Car{

	@Override
	public void turnDirection(String dir) {
		// TODO Auto-generated method stub
		if(dir.equals("Left") || dir.equals("left")) {
			System.out.println("Slavia is turning left");
		}if(dir.equalsIgnoreCase("right")) {
			System.out.println("Slavia is turning right");
		}
		
	}

	@Override
	public void accelerate(int points) {
		// TODO Auto-generated method stub
		if(points<=100&&points>=100) {
			System.out.println("Slavia Speed is : "+points);
		}
		
		
	}

	@Override
	public void stop() {
		System.out.println("Slavia has stopped");
	}
	public void sunRoof() {
		System.out.println("Slavia has engagged with sunRoof");
	}

}
