package com.EmployeeSalary;

public class EmployeeSalaryAnalyzer {

	private String name;
	private String dept;
	private String gender;

	private double salary;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "EmployeeSalaryAnalyzer [name=" + name + ", dept=" + dept + ", gender=" + gender + ", salary=" + salary
				+ "]";
	}

	public EmployeeSalaryAnalyzer(String name, String dept, String gender, double salary) {
		super();
		this.name = name;
		this.dept = dept;
		this.gender = gender;
		this.salary = salary;
	}

}