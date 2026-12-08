package com.FileIO;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Newtest5 {

	public static void main(String[] args) throws IOException {

		System.out.println("Main Method Started !!");
		
		FileWriter fw = new FileWriter("C:\\Users\\Public\\java\\Hello3.txt");
	
		PrintWriter pw = new PrintWriter("C:\\Users\\Public\\java\\Hello2.txt");
		pw.println("Hello.... Java is Simple !!");
		pw.println("Today is sunday !!");
		pw.flush();
		
//		BufferedWriter bw = new BufferedWriter(fw);
//		
//		bw.write(40);
//		bw.newLine();
//		bw.write('A');
//		bw.newLine();
//		bw.write('B');
//		bw.flush();
		
//		fw.write('A');
//		fw.write('\n');
//		fw.write(65);
//		fw.write("Java is simple !!");
//		fw.flush();
	}
}
