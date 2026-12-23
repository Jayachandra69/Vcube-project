package com.java8features;
// If there is only one abstract method in any interface we don't need to create a class and implement the methods !!
//Instead we just need to create () -> {statements}; called Lambda expressions in the java 8 Features !!
public class J8demo3 {

	public static void main(String[] args) {

		Runnable m =() ->{
			for(int i=0;i<=10;i++) {
				System.out.println("Run : " + i);
			}
		};
		
		Thread t = new Thread(m);
		t.start();
		for(int i=0;i<=10;i++) {
			System.out.println("Main : " + i);
		}
	}
}
