package com.staticBlock;

public class Demo {
	public static void main(String[] args) {

		Demo demo = new Demo();
		demo.show();
	}

	static {
		System.out.println("Hello ");
	}
	static {
		System.out.println("Hello 1 ");
	}
	static {
		System.out.println("Hello 2 ");
	}
	static {
		System.out.println("Hello  3");
	}
	static {
		System.out.println("Hello 4 ");
	}

	void show() {
		System.out.println("Without static ");
	}

}
