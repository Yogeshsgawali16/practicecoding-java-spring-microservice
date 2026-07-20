package com.management.test;

import com.management.Organizer;

public class Test {
	public static void main(String[] args) {
		Organizer organizer = new Organizer();
		organizer.setId(1);
		organizer.setName("Yogesh");
		System.out.println(organizer.toString());
		System.out.println(organizer.getId());
	}
}
