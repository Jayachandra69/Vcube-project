package com.StringHandling;
//concat method - we can only do String Concatenation.
//+ Operator we can concatenate any data type.
public class TestStr3 {

	public static void main(String[] args) {

		String s1 = "Hello";
		String s2 = "Java";
		String s3 = s1.concat(s2);
		System.out.println(s3);//HelloJava
		
		
		String s4 = "Virat";
		String s5 = "Kohli";
		int i = 1234;
		String s6 = s4 + s5 + i;
		System.out.println(s6);//ViratKohli1234
	}
}
