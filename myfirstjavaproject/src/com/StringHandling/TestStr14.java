package com.StringHandling;

public class TestStr14 {

	public static void main(String[] args) {

		System.out.println("Main Method Started !!");
		String s1 ="";
		String s2 =new String();
//	    String s3 =null;
	    String s4 =" ";
	    
	    System.out.println(s1.isEmpty());//true  isEmpty()-->Returns true if, and only if, length() is 0 
	    System.out.println(s1.isBlank());//true  isBlank()-->Returns true if the string is empty or 
//	                                                contains only white space codepoints, otherwise false.
	    
	    System.out.println(s2.isEmpty());//true
	    System.out.println(s2.isBlank());//true
	    
//	    System.out.println(s3.isEmpty());//NullPointerException
//	    System.out.println(s3.isBlank());//NullPointerException
	    
	    System.out.println(s4.isEmpty());//false
	    System.out.println(s4.isBlank());//true
	}
}
