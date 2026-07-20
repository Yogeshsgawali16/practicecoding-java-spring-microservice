package com.JAVANew;

interface Abc {
	void show(int a, int b);
}

public class Lambdas {

	public static void main(String[] args) {

		Abc abc = (x, y) -> System.out.println("sum : " + (x * y));

		abc.show(10, 67);

	}

}
