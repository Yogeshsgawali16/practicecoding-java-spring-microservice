package Excutor;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public interface Excutor {

	public static void main(String[] args) {

		ThreadPoolExecutor excutor = new ThreadPoolExecutor(2, 4, 60, TimeUnit.SECONDS, new LinkedBlockingQueue<>());
		excutor.execute(() -> {
			System.out.println("Task executed by Executor");
		});

	}
}
