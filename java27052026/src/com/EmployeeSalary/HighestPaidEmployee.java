package com.EmployeeSalary;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class HighestPaidEmployee {

	public static void main(String[] args) {

		List<EmployeeSalaryAnalyzer> E2 = new ArrayList<EmployeeSalaryAnalyzer>();

		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Male", 10928.3));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Female", 23432.11));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Male", 23211.32));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Female", 11123.32));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Male", 123211));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Female", 12421));

		Optional<EmployeeSalaryAnalyzer> highestPaid = E2.stream()
				.max(Comparator.comparing(EmployeeSalaryAnalyzer::getSalary));

		System.out.println(highestPaid);
	}

}
