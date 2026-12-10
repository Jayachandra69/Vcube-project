package com.StringHandling;

import java.util.Scanner;
// Reversing a String !!--> 5 Ways
//Using -->charAt()  --> 1st Way !!
public class TestStr5 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A String :");
		String s = sc.next();
		String rev = "";
		
		for(int i=0;i<s.length();i++) {
//			System.out.println(s.charAt(i));
			rev = s.charAt(i) + rev;
		}
		System.out.println("Reverse String of given String is : " + rev);
	}
}
