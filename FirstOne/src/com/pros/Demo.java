package com.pros;

interface Printer {
	default void print() {
		System.out.println("Printer");
	}
}

abstract class Device {
	static {
		System.out.println("Device Static");//1
	}
	{
		System.out.println("Device Init");//5
	}

	Device() {
		System.out.println("Device Constructor");//6
	}

	void show() {
		System.out.println("Device Show");
	}

	static void info() {
		System.out.println("Device Info");//15
	}
}

class Computer extends Device implements Printer {
	static int x = initializeX();
	int value = initializeValue();
	static {
		System.out.println("Computer Static");//3
	}
	{
		System.out.println("Computer Init");//8
	}

	Computer() {
		this(10);
		System.out.println("Computer Default Constructor");//10
	}

	Computer(int a) {
		System.out.println("Computer Parameterized Constructor");//9
	}

	static int initializeX() {
		System.out.println("Static Variable x Initialized");//2
		return 100;
	}

	int initializeValue() {
		System.out.println("Instance Variable value Initialized");//7
		return 50;
	}

	@Override
	void show() {
		System.out.println("Computer Show");//13
	}

	static void info() {
		System.out.println("Computer Info");
	}
}

class Laptop extends Computer {
	static {
		System.out.println("Laptop Static");//4
	}
	{
		System.out.println("Laptop Init");//11
	}

	Laptop() {
		super();
		System.out.println("Laptop Constructor");//12
	}

	@Override
	void show() {
		super.show();
		System.out.println("Laptop Show");//14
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