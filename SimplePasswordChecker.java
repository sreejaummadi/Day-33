package com.codegnan.oop.interfaces;

public class SimplePasswordChecker implements PasswordChecker{

	@Override
	public void checklength(String password) {
		System.out.println("Password Length: "+password.length());
		
	}

	@Override
	public String chechComplexity(String password) {
		int length=password.length();
		if(length<8) {
			return "Weak";
		}else if(length==8) {
			return "Medium";
		}else {
			return "Strong";
		}
	}

}
