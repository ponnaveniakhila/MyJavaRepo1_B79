package com.connections;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnetionEst {
	public static  Connection giveConnection() {
		Connection con=null;
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/vehicleServiceDb", "root",
				"Shameena");
		
		}catch(Exception e) {
			System.out.println(e);
		}
		return con;

	}
}
