package com.StringHandling;

public class TestStr15 {

	public static void main(String[] args) {

		String str =String.join("-", "Java","is","simple");
		
		System.out.println(str);
		
		String s1 ="Good Morning have a nice day";
		String [] words = s1.split("\\s");
		int count =0;
		for(String word :words) {
			count++;
			System.out.println(word);
//			if(word.startsWith("Mo")) {
//				count++;
//				System.out.println(word);
//			}
		}
		System.out.println("Count of the Words Are : "+ count);
		System.out.println(s1.length());
	}
}
