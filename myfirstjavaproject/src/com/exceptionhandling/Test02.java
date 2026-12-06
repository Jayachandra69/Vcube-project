package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test02 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("Main Method Started !! ");
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			
//			Step 1 : Load the Driver Class !!
			Class.forName("com.mysql.cj.jdbc.Driver");
//			Step 2 : Establish The Connection !!
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_B767", "root", "root");
			
		    ps = con.prepareStatement("SELECT *FROM STUDENT");
			
			rs = ps.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getInt(1) +":" + rs.getString(2) + ":" + rs.getInt(3));
				System.out.println("--------------------");
			}
		}finally {
			if(con != null) {
				con.close();
			}
			if(ps != null) {
				ps.close();
			}
			if(rs != null){
				rs.close();
			}
		}
		
	}
}

