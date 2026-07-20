
package com.example;

interface abc {
	void sayname(String s);
}

public class lamdha {
	public static void main(String[] args) {

		abc l = (name) -> {
			System.out.println(name);
		};

		l.sayname("Yogesh");
	}
}
