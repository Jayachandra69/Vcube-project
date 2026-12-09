package com.StringHandling;

public class TestStr2 {

	public static void main(String[] args) {

		String s1 = "Sachin";
		String s2 = "Tendulkar";
		s1.concat(s2);//Only Concatenation done 
		System.out.println(s1);//Sachin
		
		String s3 = "Mahendra Singh ";
		String s4 = "Dhoni";
		s4 = s3.concat(s4);//Re-assigning after Concatenation
		System.out.println(s4);//Mahendra Singh Dhoni
	}

}
