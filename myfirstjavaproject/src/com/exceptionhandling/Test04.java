package com.exceptionhandling;

import java.io.File;
import java.io.IOException;
//If the Method throws any exception ,the called method also must
//call the exception or its parent exception is called as Exception Propagation !! 
public class Test04 {

	void main(String[] args) throws Exception {

		System.out.println("main Method Started !!");
		hello();
	}
	
	void hello() throws IOException {
		File f = new File("C:\\Users\\Public\\java\\java.txt");
		f.createNewFile();
	}
}
