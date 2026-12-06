package com.exceptionhandling;

import java.util.Scanner;

public class Test06 {

	public static void main(String[] args) throws DriverException {

		System.out.println("Main Method Started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The age :");
		int age = sc.nextInt();
		
		if(age > 18) {
			System.out.println("You are Eligible for Driving !!");
		}else {
			throw new DriverException("You are not Eligible For Driving -> Age Below 18 !!");
		}
	}
}
