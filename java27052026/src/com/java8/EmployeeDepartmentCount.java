package com.java8;

public class EmployeeDepartmentCount {

	private String name;
	private String Department;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return Department;
	}

	public void setDepartment(String department) {
		Department = department;
	}

	@Override
	public String toString() {
		return "EmployeeDepartmentCount [name=" + name + ", Department=" + Department + "]";
	}

	public EmployeeDepartmentCount(String name, String department) {
		super();
		this.name = name;
		Department = department;
	}

}
