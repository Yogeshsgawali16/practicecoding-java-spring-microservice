package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee {

	public static void main(String[] args) {
		List<EmplyeeDetails> l1 = new ArrayList<EmplyeeDetails>();
		l1.add(new EmplyeeDetails("Yogesh", 29));
		l1.add(new EmplyeeDetails("AK", 32));
		l1.add(new EmplyeeDetails("JK", 92));
		l1.add(new EmplyeeDetails("VK", 42));
		l1.add(new EmplyeeDetails("PK", 32));
		l1.add(new EmplyeeDetails("LK", 32));

		long l2 = l1.stream().filter(emp -> emp.getAge() > 40).count();
		System.out.println(l2);

		Map<Integer, Long> result = l1.stream()
				.collect(Collectors.groupingBy(EmplyeeDetails::getAge, Collectors.counting()));
		System.out.println(result);

	}

}
