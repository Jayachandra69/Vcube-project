package com.FileIO;

import java.io.File;
import java.io.IOException;

public class Newtest3 {

	public static void main(String[] args) throws IOException {
		
		File f1 = new File("C:\\Users\\Public\\java\\img");
		f1.mkdir();
		
		File f2 = new File(f1,"hello.txt");
		f2.createNewFile();

//		Printing all the file names in a folder with count of files !!
		System.out.println("---------------------------------");
		File f = new File("C:\\Users\\eedal\\OneDrive\\Pictures\\Screenshots");
		int count =0;
		
		String[] names = f.list();
		
		for(String name : names) {
			System.out.println(name);
			count++;
		}
		System.out.println("Total number of files in the folder Are : " + count);
	}
}
