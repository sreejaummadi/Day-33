package com.codegnan.oop.interfaces;

public class Main {

	public static void main(String[] args) {
		PasswordChecker p1=new SimplePasswordChecker();
		p1.checklength("Sreeja@100");
		System.out.println(p1.chechComplexity("Sreeja"));
	}
}
