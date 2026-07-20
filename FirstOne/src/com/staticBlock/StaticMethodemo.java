package com.staticBlock;

public class StaticMethodemo {
	public static void main(String[] args) {
		StaticMethodemo.method1();
	}

	static void method1() {
		System.out.println("Hello method 1 ");
	}

	static {
		System.out.println("Inside static block ");
	}
}
