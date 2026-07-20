package com.practise;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorframeWork {

	public static void main(String[] args) {
//		Thread t = new Thread();
//		t.start();
//		System.out.println(t); before Executor Hard to manage many threads

		// ✅ With Executor Framework:

		// Better performance

		ExecutorService executorService = Executors.newFixedThreadPool(3);

		for (int i = 1; i <= 5; i++) {
			executorService.execute(new Task(i));
		}
		executorService.shutdown();
	}

}

class Task implements Runnable {
	int id;

	Task(int id) {
		this.id = id;
	}

	public void run() {
		System.out.println("Task " + id + " executed by " + Thread.currentThread().getName());
	}
}
