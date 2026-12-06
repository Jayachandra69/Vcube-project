package com.exceptionhandling;

import java.io.File;
//Creating the file !!
public class IOException {

	public static void main(String[] args) {
		System.out.println("Main method Started !!");

		File f = new File("C:\\Users\\Public\\java\\jv.txt");
		
		try {
			boolean status = f.createNewFile();
			if(status)
				System.out.println("File Has Been Created Successfully !!");
			else
				System.out.println("Something went Wrong !!");
		} catch (java.io.IOException e) {
			e.printStackTrace();
		}
		
		System.out.println("Main method Ended !!");
	}

}
