package com.exceptionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class EHfileread {

	public static void main(String[] args) throws IOException, InterruptedException {
		File f = new File("C:\\Users\\eedal\\OneDrive\\Documents\\eclipse\\jc.txt");

		f.createNewFile();

		FileReader fr = new FileReader(f);
		int i = fr.read();
		while (i != -1) {
			System.out.print((char)i);
			Thread.sleep(250);
			i = fr.read();
		}
		fr.close();

	}
}
