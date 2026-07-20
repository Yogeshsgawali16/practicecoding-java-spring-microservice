package com.OOP;

public class Encapsulations {

	private int id;
	private String name;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Encapsulations(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

}
