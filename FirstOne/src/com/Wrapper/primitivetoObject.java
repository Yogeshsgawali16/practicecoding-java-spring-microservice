package com.Wrapper;

public class primitivetoObject {
	public static void main(String[] args) {
		int x = 10;
		System.out.println(x);
		Integer y = Integer.valueOf(x);
		y.intValue();
		System.out.println(x);
		System.out.println(y);
	}

}
