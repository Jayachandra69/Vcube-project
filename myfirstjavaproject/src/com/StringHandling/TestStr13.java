package com.StringHandling;

public class TestStr13 {

	public static void main(String[] args) {

		System.out.println("Main method Started !!");
		String s1 ="Java";//Storing in SCP !
		String s2 = new String("Java");//Storing in Heap !!
		
		s2 = s2.intern();//Converting memory from heap to SCP is called intern() !!
		System.out.println(s1 == s2);
		
		String str = "Java is simple by Srikanth Sir";
		
		System.out.println(str.indexOf('i'));//5
		System.out.println(str.indexOf('i',str.indexOf('i')+1));//9
		System.out.println(str.indexOf('i',str.indexOf('i',str.indexOf('i')+1)+1));//20
		System.out.println(str.lastIndexOf('i'));//28
	}
}
