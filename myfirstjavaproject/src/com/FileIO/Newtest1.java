package com.FileIO;

import java.io.File;
import java.io.IOException;

public class Newtest1 {

	public static void main(String[] args) throws IOException {

		System.out.println("Main Method Started !!");
		File f = new File("C:\\Users\\Public\\java\\java.txt");
		boolean status = f.createNewFile();
		
//		To check for the permissions to the file !!
		f.canExecute();
		f.canRead();
		f.canWrite();
		
		if(status) {
			System.out.println("File Created Successfully !!");
		}else {
			System.out.println("Something Went Wrong !!");
		}
	}

}
