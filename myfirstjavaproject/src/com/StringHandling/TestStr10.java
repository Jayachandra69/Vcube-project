package com.StringHandling;

import java.util.Scanner;

public class TestStr10 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your username :");
		String username = sc.nextLine();
		
		System.out.println("Enter the Password :");
		String password = sc.nextLine();
		
		if(username.equalsIgnoreCase("Admin") && password.equals("Admin@123")) {
			System.out.println("Welcome to Homepage !!");
		}else {
			System.err.println("Something went wrong or Invalid credentials !!");
		}
		sc.close();
	}
}
