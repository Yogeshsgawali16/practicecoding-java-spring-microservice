package com.EmployeeSalary;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeSalaryAnalyzerStreamAPI {

	public static void main(String[] args) {

		List<EmployeeSalaryAnalyzer> E2 = new ArrayList<EmployeeSalaryAnalyzer>();

		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Male", 10928.3));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Female", 23432.11));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Male", 23211.32));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Female", 11123.32));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Male", 123211));
		E2.add(new EmployeeSalaryAnalyzer("Yogesh", "IT", "Female", 12421));

		Map<String, Double> E3 = E2.stream().collect(Collectors.groupingBy(EmployeeSalaryAnalyzer::getGender,
				Collectors.averagingDouble(EmployeeSalaryAnalyzer::getSalary)));

		System.out.println(E3);

	}

}
