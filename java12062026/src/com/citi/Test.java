package com.citi;

public class Test {
	public static void main(String[] args) {

		Employee e1 = new Employee(1, "A");
		Employee e2 = new Employee(1, "A");

		System.out.println(e1.equals(e2));
		System.out.println(e1.hashCode() == e2.hashCode());

	}

}
