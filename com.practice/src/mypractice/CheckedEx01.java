package mypractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CheckedEx01 {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Connection con=null;
		ResultSet rs=null;
		Statement st=null;
		try {
		// step1) Load the driver class.
		// Class.forName("com.mysql.cj.jdbc.Driver"); // it will give the Unhandled
		// exception type ClassNotFoundException
		// jdbc created by Driver|| we are creating connection with jdbc with mysql.
		// Class.forName("com.mysql.cj.jdbc.Driver"); // this is reflection api. we can
		// use out side functionalities in
		// jav.
		// we need to download,
		System.out.println("load sucessfull!!");
		// DriverManager.getConnection("jdbc:mysql://localhost:3306/BATCH79","root","Shameena")
		// When calling the getconnection the exception //Unhandle exception type
		// SQLException so need to throws SQLException
		//Connection is an interface in Java JDBC. It belongs to the java.sql package.
		//It represents an active connection/session between a Java application and a database.  
		//We need to import import java.sql.Connection;
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/BATCH79", "root", "Shameena");
		 st = con.createStatement(); 
		// is a method form Connection, it is a instance method, so call it using  obj reference
		String sql = "select * from STUDENT";
		// In statement interface we have the method exuteQuery(string sql) return
		// Resultset
		// it throw an error so need to import import java.sql.ResultSet;
		 rs = st.executeQuery(sql);// update delte
		// rs.next() return the boolean;
		while (rs.next()) {
			System.out.print(rs.getInt(1) + " ");
			System.out.print(rs.getString(2) + " ");
			// 1,2,3 are the column number
			System.out.print(rs.getInt(3) + " ");
			System.out.println();
		}
		}
		finally {
		//step5)close() resources
			//here if the connection failes in the starting here you will get the nullpointer exception so for that we need to write
		if(rs!= null) {
			rs.close();}
		if (st!= null){
		st.close(); }
		// which is last uses that is need to first closes
		
		if (con!= null){con.close();}
		}

	}

}
