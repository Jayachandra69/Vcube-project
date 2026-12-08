package com.FileIO;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

// De-serilization !!
public class Newtest7 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		System.out.println("Main Method Started !!");
		File f = new File("C:\\Users\\Public\\java\\Employee.txt");
		FileInputStream fis = new FileInputStream(f);
		ObjectInputStream ois = new ObjectInputStream(fis);
		
		Employee emp = (Employee)ois.readObject();
		System.out.println(emp.username);
		System.out.println(emp.password);
		
		System.out.println("Main Method Ended !!");
	}
}
