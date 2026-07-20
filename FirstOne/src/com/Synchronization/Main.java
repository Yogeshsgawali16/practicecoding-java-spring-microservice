package com.Synchronization;

class Demo {
	int count = 0;

	synchronized void mymethod() {

		count++;
		System.out.println(Thread.currentThread().getName() + " :  " + count);
	}

}

public class Main {
	public static void main(String[] args) throws InterruptedException {
		Demo demo = new Demo();

		Thread thread = new Thread(() -> {
			for (int i = 0; i < 5; i++) {
				demo.mymethod();

			}

		});

		Thread t2 = new Thread(() -> {
			for (int i = 0; i < 5; i++) {
				demo.mymethod();
			}
		});

		thread.start();
		t2.start();
		thread.join();
		t2.join();

	}
}
