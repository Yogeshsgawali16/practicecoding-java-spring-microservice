package com.JAVA8;

import java.util.*;

public class EmpUsingMap {

	public static void main(String[] args) {

		List<Employee> e1 = new ArrayList<Employee>();

		e1.add(new Employee("Kal", 23));
		e1.add(new Employee("Viyu", 2));
		e1.add(new Employee("Sanu", 3));

		long e2 = e1.stream().map(e -> e.getAge() < 10).count();
		System.out.println(e2);

	}
}
