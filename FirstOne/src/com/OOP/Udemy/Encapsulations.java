package com.OOP.Udemy;

import java.security.PublicKey;

public class Encapsulations {

	private String name;
	private int id;

//These fields cannot be accessed directly from outside the class.
	public String getName() {
		return name;// Used to read the values.
	}

	public void setName(String name) {
		this.name = name;// Used to modify the values

	}

	public int getId() {
		return id;// Used to read the values.
	}

	public void setId(int id) {
		// this.id = id;// Used to modify the values.
		if (id > 0) {
			this.id = id;

		} else {
			System.out.println("Invalid Id");
		}
	}

	public static void main(String[] args) {
		Encapsulations encapsulations = new Encapsulations();
		encapsulations.setId(0);
		encapsulations.setName("Yogesh");

		System.out.println(encapsulations.getId());

		System.out.println(encapsulations.getName());

	}
}
