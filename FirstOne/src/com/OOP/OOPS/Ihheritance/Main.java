package com.OOP.OOPS.Ihheritance;

class animal {
	void eat() {
		System.out.println("Eating");
	}
}

class Dog extends animal {
	void bark() {
		System.out.println("Barking");
	}
}

public class Main {

	public static void main(String[] args) {
		Dog dog = new Dog();
		dog.bark();
	}

}
