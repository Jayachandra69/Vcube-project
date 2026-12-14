package com.StringHandling;

public class TestStr16 {

	public static void main(String[] args) {

		String str ="java is simple";
		str =str.replace('i', 'e');
		System.out.println(str);
		
		str = str.replace("java", "Spring Boot");
		System.out.println(str);
	}
}
