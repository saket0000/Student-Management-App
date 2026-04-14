package com.student.manage;

import java.sql.Connection;
import java.sql.DriverManager;

public class CP {
	
	static Connection con;
	
	public static Connection create() {
		try {
			//load the driver
			Class.forName("com.mysql.jdbc.Driver");
			
			//create the connection.... user, password)
			String user="root";
			String password="admin";
			String url="jdbc:mysql://localhost:3306/student_manage";
			
			con=DriverManager.getConnection(url,user,password);
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
