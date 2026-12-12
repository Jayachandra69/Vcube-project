package com.StringHandling;
//Converting array of char to String !!

public class TestStr9 {

	public static void main(String[] args) {

		char [] ch = {'j','a','v','a'};
		String s1 = String.copyValueOf(ch);
		System.out.println(s1);//java
		
		char [] ch1 = {'j','a','v','a','i','s','s','i','m','p','l','e'};
		String s2 = String.copyValueOf(ch1, 6, 6);//From 6->6 characters -- simple
		System.out.println(s2);
		System.out.println("*************************");
		
		String [] names = {"J2SE","J2EE","SPRING","SQL","MICROSERVICES","JDBC","SPRING BOOT"};
		
		for(String name :names) {
//			if(name.startsWith("S"))
//			System.out.println(name);
			if(name.toLowerCase().startsWith("j") && name.toUpperCase().endsWith("E"))
			System.out.println(name);
		}
	}
}
