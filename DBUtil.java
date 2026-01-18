package com.wipro.bank.util;
import java.sql.*;
public class DBUtil{
	public static Connection getDBConnection(){
		Connection con=null;
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String DB_URL = "jdbc:mysql://localhost:3306/mybank?user=root&password=openMySql802001";
			con = DriverManager.getConnection(DB_URL);
			return con;
		}
		catch(Exception e){
			System.out.println(e);
			return null;
		}
		
	}
}