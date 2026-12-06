package com.exceptionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class CheckedExcp {

	public static void main(String[] args) throws IOException, InterruptedException {

		File f = new File("C:\\Users\\Public\\java\\jv.txt");
		
		FileReader fr = new FileReader(f);
		
		int i = fr.read();//Reads a Single Character !!
		
		while(i != -1) {
			System.out.print((char)i);
			Thread.sleep(200);//Unhandled exception type InterruptedException
			i = fr.read();
		}
		fr.close();
	}
}
