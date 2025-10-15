package com.codegnan.oop.interfaces;

public class Fortuner implements Car{

	@Override
	public void turnDirection(String dir) {
		if(dir.equals("Left") || dir.equals("left")) {
			System.out.println("Fortuner is turning left");
		}if(dir.equalsIgnoreCase("right")) {
			System.out.println("Fortuner is turning right");
		}
		
	}

	@Override
	public void accelerate(int points) {
		if(points<=100&&points>=10) {
			System.out.println("Fortuner Speed is : "+points);
		}
		
	}

	@Override
	public void stop() {
		// TODO Auto-generated method stub
		System.out.println("Fortuner has stopped");
		
	}
	public void fourWheel() {
		System.out.println("Fortuner engagged with four wheels");
	}

}
