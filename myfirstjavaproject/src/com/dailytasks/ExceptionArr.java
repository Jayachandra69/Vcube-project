package com.dailytasks;

public class ExceptionArr {

	public static void main(String[] args) {
		System.out.println("Main Method Started !!");
		try {
			System.out.println("In Try :");
			System.out.println(0/0);//ArithmeticException: / by zero
			System.out.println(10.0/0.0);//Infinity - Floating point values !
			System.out.println(0.0/0);//NaN- Not a Number !!
			System.out.println(0/0.0);//NaN
		}catch(Exception e){
			System.err.println("In catch");
			e.printStackTrace();
		}
		System.out.println("Main Method Ended !!");
	}
}
