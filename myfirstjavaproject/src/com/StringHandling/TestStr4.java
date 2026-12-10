package com.StringHandling;

public class TestStr4 {

	public static void main(String[] args) {

		String s1 = new String();
		System.out.println(s1);//Prints empty space instead of object's
//		address because of the empty Constructor !!
		
		System.out.println("*********************");
		int arr[] = {1,2,3};
		System.out.println(arr);//address
		String str = "abc";
		char data[] = {'a','b','c'};
		String str1 = new String(data);//char[] --> returns String !
		
		System.out.println(data);//abc
		System.out.println(str1);//abc
		
		System.out.println(str == str1);//false
		System.out.println(str.equals(str1));//true
	}
}
