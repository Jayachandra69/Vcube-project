package com.StringHandling;

import java.util.Scanner;
// Check whether the String is Palindrome or not !!
public class TestStr6 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A String :");
		String s = sc.next();
		String rev = "";
		
		
		for(int i=0;i<s.length();i++) {
			rev = s.charAt(i) + rev;
		}
		System.out.println("Reverse Value is : " + rev);
		if(s.equalsIgnoreCase(rev)) {
			System.out.println("The Given String is Palindrome !!");
		}else {
			System.out.println("The Given String not a is Palindrome !!");
		}
	}
}
