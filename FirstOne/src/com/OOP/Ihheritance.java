package com.OOP;

class Parent {
	void show() {
		System.out.println("Parent class method");
	}
}

class Child extends Parent {
	void display() {
		System.out.println("Child class method");
	}
}

public class Ihheritance {
	public static void main(String[] args) {
		Child obj = new Child();

		obj.show(); // inherited from Parent ✅
		obj.display(); // Child's own method ✅
	}
}