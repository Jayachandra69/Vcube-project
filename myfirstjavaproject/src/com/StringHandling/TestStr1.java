package com.StringHandling;
// Multiple ways to create a string !!
public class TestStr1 {

	public static void main(String[] args) {

		String s1 = "Java";//String Literal -> 1 object
		String s2 = "Java";//0 Objects
		String s3 = "Java";//0 Objects
		
		String s4 = new String("SQL");//String Object -> Stores inside Heap Area + SCP
		String s5 = new String("SQL");//Stores inside Heap Area only -> 1 object
		String s6 = "SQL";//Stores in SCP pointing to s4 --> 0 objects are created !!
		
		String s7 = new String(s6);// 1 Object
		String s8 = s6 + s3;//Concatenation operator
		String s9 = s8;//Re-Assigning and creating the String !!
	}

}
