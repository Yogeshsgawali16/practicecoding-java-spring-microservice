package com.scopeType;

public class LocalInstGlobal {
	static int d = 50;

	public static void show() {

		int c = 20;
		System.out.println("Variable C " + c);
	}

	int a = 10;// instance variables

	public static void main(String[] args) {
		int b = 20;// local variables

		LocalInstGlobal global = new LocalInstGlobal();
		System.out.println("variables A" + global.a);
		System.out.println("Variables B " + b);
		System.out.println("Variables D " + d);
		LocalInstGlobal.show();
	}

}
