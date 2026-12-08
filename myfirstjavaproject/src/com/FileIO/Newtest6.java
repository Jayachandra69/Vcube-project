package com.FileIO;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
// Serialization !!
class Employee implements Serializable{
	String username = "jayachandra";
	transient String password = "Java@1234";
}

public class Newtest6 {

	public static void main(String[] args) throws IOException {
		System.out.println("Main Method Started !!");
		
		Employee emp1 = new Employee();
		File f = new File("C:\\Users\\Public\\java\\Employee.txt");
		FileOutputStream fos = new FileOutputStream(f);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(emp1);
	}
}
