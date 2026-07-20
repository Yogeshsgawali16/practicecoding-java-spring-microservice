package com.practise;

class Taskss implements Runnable {
	public void run() {
		System.out.println("Running : " + Thread.currentThread().getName());
	}
}

public class ConcurrencyDemo {
	public static void main(String[] args) {
		Thread thread = new Thread(new Taskss());
		Thread thread2 = new Thread(new Taskss());
		thread.start();
		thread2.start();
	}

}
