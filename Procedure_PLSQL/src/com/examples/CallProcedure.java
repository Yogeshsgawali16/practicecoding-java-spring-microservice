package com.examples;

import java.sql.Connection;
import java.sql.DriverManager;

public class CallProcedure {

	public static void main(String[] args) {

		try {

			Class.forName("oracle.jdbc.driver.OracleDriver ");
			
			Connection con = DriverManager.getConnection("url, username, password");
			

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
