package com.SeniorMostEmployee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class SeniorMostEmployee {

	public static void main(String[] args) {

		List<Employee> E1 = new ArrayList<Employee>();
		E1.add(new Employee("AK", 23));
		E1.add(new Employee("Sanu", 3));
		E1.add(new Employee("Viyu", 2));
		E1.add(new Employee("Tnu", 47));
		E1.add(new Employee("Yog", 29));
		E1.add(new Employee("Pnt", 32));
		E1.add(new Employee("Abhi", 36));

		Optional<Employee> E2 = E1.stream().max(Comparator.comparing(Employee::getAge));

		System.out.println(E2);

		// jUNIORmOSTemPLOYEE'

		Optional<Employee> E3 = E1.stream().min(Comparator.comparing(Employee::getAge));
		System.out.println(E3);

	}

}
