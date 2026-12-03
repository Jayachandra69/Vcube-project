package com.Snippets;

public class Test05 {

	public static void main(String[] args) {

		try {
			int a=10/0;
			System.out.println("A");	
		}
		catch(ArithmeticException e) {
			System.out.println("B");
		}
		finally {
			System.out.println("C");
		}
		System.out.println("D");
	}
}
