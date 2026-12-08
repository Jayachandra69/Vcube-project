package com.FileIO;

import java.io.File;
import java.io.IOException;

public class Newtest2 {

	public static void main(String[] args) throws IOException {

		System.out.println("Main Method Started !!");
		File f = new File("C:\\Users\\Public\\java\\Hello.txt");
		
		if(!f.exists()) {
			f.createNewFile();
			System.out.println("File Created Successfully !!");
		}else {
			System.out.println("File Already Exists !!");
		}
		//f.delete();//To delete the Existing file !!
	}
}
