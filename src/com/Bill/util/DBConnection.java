package com.Bill.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
public static	Connection giveconnection() {
		 try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/electricity_billing";
			String uname="root";
			String pass="12345678";
			 Connection con=DriverManager.getConnection(url,uname,pass);
			 return con;
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}
}
