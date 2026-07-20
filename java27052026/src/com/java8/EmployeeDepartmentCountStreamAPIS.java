package com.java8;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeDepartmentCountStreamAPIS {

	public static void main(String[] args) {

		List<EmployeeDepartmentCount> E1 = new ArrayList<EmployeeDepartmentCount>();

		E1.add(new EmployeeDepartmentCount("Yogesh", "IT"));
		E1.add(new EmployeeDepartmentCount("ALK", "COMP"));
		E1.add(new EmployeeDepartmentCount("nishh", "MECH"));
		E1.add(new EmployeeDepartmentCount("aksh", "CIVIL"));
		E1.add(new EmployeeDepartmentCount("sach", "IT"));
		E1.add(new EmployeeDepartmentCount("Hit", "IT"));

		Map<String, Long> E2 = E1.stream()
				.collect(Collectors.groupingBy(EmployeeDepartmentCount::getDepartment, Collectors.counting()));

		System.out.println(E2);
	}

}
