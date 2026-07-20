package com.StreamAPI.ASOMFE;

import java.util.*;
import java.util.stream.Collectors;

public class AVSE {
	private List<Employee> l1 = new ArrayList<Employee>();

	public List<Employee> getL1() {
		return l1;
	}

	public AVSE() {
		l1.add(new Employee("Yogesh", 1, "Male", 98500));

		l1.add(new Employee("AK", 2, "Male", 985200));

		l1.add(new Employee("Nish", 3, "Female", 985300));

		l1.add(new Employee("Viyu", 4, "Male", 9842500));
		l1.add(new Employee("Sanu", 5, "Female", 9843500));
	}

	public static void main(String[] args) {

		AVSE avse = new AVSE();
		List<Employee> list = avse.getL1();

		Map<String, Double> l3 = list.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
		System.out.println(l3);

	}

}
