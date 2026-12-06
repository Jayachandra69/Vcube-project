package com.exceptionhandling;

import java.util.Scanner;
//Instead of JVM throwing the Exception we do it Explicitly we use throw keyword !!
public class Test05 {

	public static void main(String[] args) {

		System.out.println("main method Started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number :");
		int a = sc.nextInt();
		
		System.out.println("Enter B Number :");
		int b = sc.nextInt();
		
		if(b != 0 ) {
			System.out.println(a/b);
		}else {
			throw new ArithmeticException("Don't send Zero's !!!");
		}
		System.out.println("Main Method Ended !!");
	}
}
