package com.StringHandling;

import java.util.Scanner;

public class TestStr11 {

	public static void main(String[] args) {

		System.out.println("Main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String str = sc.next();
		
		char[] ch =str.toCharArray();
		
		System.out.println("Reverse string using toCharArray() :");
		for(int i = ch.length-1;i>=0;i--) {
			System.out.print(ch[i]);
		}
		
		System.out.println();
		byte[] bytes =str.getBytes();
		
		System.out.println("Reverse String using getBytes() :");
		for(int i =bytes.length-1;i>=0;i--) {
			System.out.print((char)bytes[i]);
		}
		sc.close();
 	}
}
