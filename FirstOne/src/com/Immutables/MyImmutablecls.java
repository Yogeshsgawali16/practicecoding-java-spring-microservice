package com.Immutables;

public final class MyImmutablecls {

	private final int id;
	private final String name;

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public MyImmutablecls(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		MyImmutablecls immutablecls = new MyImmutablecls(1, " Yogesh");
		System.out.println(immutablecls.id + immutablecls.name);
	}

}
