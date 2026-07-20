package com.EmployeeAverageAgeByDepartment;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeAverageAgeByDepartment {

	public static void main(String[] args) {

		List<Employee> l1 = new ArrayList<Employee>();

		l1.add(new Employee("Yogesh", "IT", 23));
		l1.add(new Employee("Ak", "IT", 13));
		l1.add(new Employee("VKS", "MECH", 53));
		l1.add(new Employee("Viyu", "CIVIL", 43));
		l1.add(new Employee("nis", "IT", 33));
		l1.add(new Employee("aksh", "Comp", 3));

		Map<String, Double> l2 = l1.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getAge)));
		System.out.println(l2);
	}

}
