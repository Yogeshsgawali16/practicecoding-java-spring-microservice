package com.StreamAPI.ASOMFE;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HighestPaidEmployee {

	public static void main(String[] args) {

		List<Employee> l2 = new ArrayList<Employee>();
		l2.add(new Employee("Yogesh", 1, "Male", 98500));

		l2.add(new Employee("AK", 2, "Male", 985200));

		l2.add(new Employee("Nish", 3, "Female", 985300));

		l2.add(new Employee("Viyu", 4, "Male", 9842500));
		l2.add(new Employee("Sanu", 5, "Female", 98500));

		Employee l3 = l2.stream().max(Comparator.comparing(Employee::getSalary)).orElse(null);

		System.out.println("Highest Salary " + l3);
	}
}
