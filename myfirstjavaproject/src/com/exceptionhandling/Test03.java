package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
//try with resources ()
//It automatically closes the Resources , we don't need to call the finally block Explicitly !!
//Multiple Resources can be declared in a single try block !!  
//Resources will be Automatically closed in the reverse order of creation !!
public class Test03 {

	public static void main(String[] args) {
		

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.getMessage();
		}
		
		
		try(
				Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_B767", "root", "root");
				
			    PreparedStatement ps = con.prepareStatement("SELECT *FROM STUDENT");
				
				ResultSet rs = ps.executeQuery();
				
				) {		
			
			while(rs.next()) {
					System.out.println(rs.getInt(1) +":" + rs.getString(2) + ":" + rs.getInt(3));
					System.out.println("--------------------");
				}
			
		}catch(SQLException e){
			e.getMessage();
		}	
	}
}
