package com.OOP.Udemy;

class parents {
	void show(int age, String name) {
		System.out.println("Age : " + age + " Name :" + name);
	}
}

class child extends parents {
	void show(int age, String name, String games) {
		System.out.println("Age : " + age + " Name : " + name + " Games :" + games);
	}
}

public class Polymophims {
	public static void main(String[] args) {
//		child child = new child();
//		child.show(54, "Appa");
//		child.show(02, "Viyu", "Criket");
//		
		parents parents = new child();
		parents.show(23, "KA");

	}

}
