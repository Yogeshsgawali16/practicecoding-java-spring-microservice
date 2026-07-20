package com.statics.example;

class ABC {
	int value;

	private ABC(int value) {

		this.value = value;
	}

	static ABC create(int value) {
		return new ABC(value);
	}

	void display() {
		System.out.println("Value: " + value);
	}

}

public class Demo {
	public static void main(String[] args) {
		ABC abc = ABC.create(12);
		abc.display();

	}

}
