package com.examples;

public class Demoss {

	public static void main(String[] args) {

		CallableStatement cs = con.prepareCall("{call add_numbers(?, ?, ?)}");

		cs.setInt(1, 10);
		cs.setInt(2, 20);

		cs.registerOutParameter(3, java.sql.Types.INTEGER);

		cs.execute();

		int sum = cs.getInt(3);
		System.out.println("Result: " + sum);

	}
}
