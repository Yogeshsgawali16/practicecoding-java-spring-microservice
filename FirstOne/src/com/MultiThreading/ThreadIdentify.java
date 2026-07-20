package com.MultiThreading;

public class ThreadIdentify {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		Thread thread = new Thread();

		System.out.println("Thread Name: " + thread.getName());
		System.out.println("Thread ID: " + thread.getId());
		
		
		Thread thread2 = new  Thread();
		thread2.start();
		
		thread2.run();
		

	}
}
