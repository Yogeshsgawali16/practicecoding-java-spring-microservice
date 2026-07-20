package com.example;

interface Printer {

	default void print() {

		System.out.println("Printer");

	}

}

abstract class Device {

	static {

		System.out.println("Device Static");

	}

	{

		System.out.println("Device Init");

	}

	Device() {

		System.out.println("Device Constructor");

	}

	void show() {

		System.out.println("Device Show");

	}

	static void info() {

		System.out.println("Device Info");

	}

}

class Computer extends Device implements Printer {

	static int x = initializeX();

	int value = initializeValue();

	static {

		System.out.println("Computer Static");

	}

	{

		System.out.println("Computer Init");

	}

	Computer() {

		this(10);

		System.out.println("Computer Default Constructor");

	}

	Computer(int a) {

		System.out.println("Computer Parameterized Constructor");

	}

	static int initializeX() {

		System.out.println("Static Variable x Initialized");

		return 100;

	}

	int initializeValue() {

		System.out.println("Instance Variable value Initialized");

		return 50;

	}

	@Override

	void show() {

		System.out.println("Computer Show");

	}

	static void info() {

		System.out.println("Computer Info");

	}

}

class Laptop extends Computer {

	static {

		System.out.println("Laptop Static");

	}

	{

		System.out.println("Laptop Init");

	}

	Laptop() {

		super();

		System.out.println("Laptop Constructor");

	}

	@Override

	void show() {

		super.show();

		System.out.println("Laptop Show");

	}

	void display() {

		info();

		super.info();

	}

}

public class Demo {

	public static void main(String[] args) {

		Device d = new Laptop();

		d.show();

		Device.info();

		((Laptop) d).display();

		((Printer) d).print();

	}

}
