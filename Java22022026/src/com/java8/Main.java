package com.java8;

import java.util.*;

public class Main {

	public static void main(String[] args) {

		List<Employee> l1 = new ArrayList<Employee>();
		l1.add(new Employee(45, "Yogesh"));
		l1.add(new Employee(57, "AK"));
		l1.add(new Employee(39, "JK"));
		l1.add(new Employee(37, "tan"));

		long l2 = l1.stream().map(Employee::getAge).filter(e -> e > 40).count();
		System.out.println(l2);

	}

}
