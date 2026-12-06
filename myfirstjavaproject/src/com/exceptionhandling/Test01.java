package com.exceptionhandling;

public class Test01 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		System.out.println(hello());
	}
	
	static int hello() {
		try{
			System.out.println("In Try !");
			System.out.println(10/0);
			return 111;
		}catch(Exception e) {
			System.out.println("In Catch !");
			return 222;
		}finally {
			System.out.println("In Finally !!");
			return 333;
		}
	}

}
