package com.StringHandling;

public class TestStr12 {

	public static void main(String[] args) {

		System.out.println("Main Method started !");
		
		String str = "Java is Simple";
		
		char[] ch = new char[10];
		
		str.getChars(8, 14, ch, 0);
		
		for(char c : ch) {
			System.out.print(c);
		}
	}
}
