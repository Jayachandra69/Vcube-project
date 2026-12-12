package com.StringHandling;

//A-Z --> 65-90
//a-z --> 97-112
public class TestStr8 {

	public static void main(String[] args) {

//		 compareTo(String anotherString)Compares two strings lexicographically. 
		String s1 = "java";
		String s2 = "Java";
		System.out.println(s1.compareTo(s2));//32
		
		String s3 = "Java";
		String s4 = "jAVA";
		System.out.println(s3.compareTo(s4));//-32
		
		String s5 = "Java";
		String s6 = "Java is simple";
		System.out.println(s5.compareTo(s6));//-10
		
		System.out.println(s6.concat(s5));//Java is simpleJava
//		System.out.println(s6.concat(10));
//		The method concat(String) in the type String is not applicable for the arguments (int)
		
		System.out.println(1234 + "java" + 10.9F + "java");//1234java10.9java
		
		String s7 = "Spring";
		String s8 = "SPRING";
		System.out.println(s7.contentEquals("Spring"));//true
		System.out.println(s7.contentEquals("S p r i n g"));//false
		System.out.println(s7.equals(s8));//False
		System.out.println(s7.equalsIgnoreCase(s8));//true
	}
}
