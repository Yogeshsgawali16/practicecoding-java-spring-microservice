package com.JAVA8;

import java.util.*;

public class Emp {

	public static void main(String[] args) {
		List<Employee> e1 = new ArrayList<Employee>();
		e1.add(new Employee("Nisha", 45));
		e1.add(new Employee("Yog", 38));
		e1.add(new Employee("Ak", 64));

		long count = e1.stream().filter(e -> e.getAge() > 40).count();
		System.out.println(count);

		e1.stream().forEach(e -> {
			if (e.getAge() > 40) {
				System.out.println(e);

			}
		});

	}

}
