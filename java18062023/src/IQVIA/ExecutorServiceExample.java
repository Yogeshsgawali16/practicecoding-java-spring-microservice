package IQVIA;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceExample {

	public static void main(String[] args) throws Exception {

		ExecutorService executor = Executors.newFixedThreadPool(3);

		Future<String> api1 = executor.submit(() -> callApi1());
		Future<String> api2 = executor.submit(() -> callApi2());
		Future<String> api3 = executor.submit(() -> callApi3());

		System.out.println(api1.get());
		System.out.println(api2.get());
		System.out.println(api3.get());

		executor.shutdown();
	}

	static String callApi1() {
		return "Response from API 1";
	}

	static String callApi2() {
		return "Response from API 2";
	}

	static String callApi3() {
		return "Response from API 3";
	}
}