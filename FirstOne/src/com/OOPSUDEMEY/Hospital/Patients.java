package com.OOPSUDEMEY.Hospital;

public class Patients {
	int id;
	String name;
	int age;

	public Patients(int id, String name, int age) {

		this.id = id;
		this.name = name;
		this.age = age;

	}

	void patients() {
		System.out.println(" Patient Id : " + id + " Name : " + name + " Age : " + age);
	}

}
