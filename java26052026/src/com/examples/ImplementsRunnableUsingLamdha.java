package com.examples;

public class ImplementsRunnableUsingLamdha {
	public static void main(String[] args) {

		Runnable runnable = new Runnable() {

			public void run() {

				System.out.println("Inside Runnables ");
			}
		};
		new Thread(runnable).start();

	}

}
