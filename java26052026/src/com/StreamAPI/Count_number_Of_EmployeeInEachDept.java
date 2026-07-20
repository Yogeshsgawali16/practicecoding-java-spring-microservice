package com.StreamAPI;

import java.util.*;
import java.util.stream.Collectors;

public class Count_number_Of_EmployeeInEachDept {

	public static void main(String[] args) {

		List<Employees> l1 = new ArrayList<Employees>();
		l1.add(new Employees("Yogesh", 1, "Comp"));
		l1.add(new Employees("Viyu", 2, "IT"));

		l1.add(new Employees("Nish", 3, "Comp"));
		l1.add(new Employees("Sanu", 4, "IT"));
		l1.add(new Employees("Tanu", 5, "IT"));

		Map<String, Long> l2 = l1.stream().collect(Collectors.groupingBy(Employees::getDept, Collectors.counting()));
		System.out.println(l2);

	}
}
