package Threads;

public class Threads {

	public static void main(String[] args) throws InterruptedException {
		Thread thread = new Thread(() -> {
			System.out.println(" Created a thread");

		});

		Thread thread2 = new Thread(() -> {
			System.out.println(" Second threads ");
		});

		Thread thread3 = new Thread(() -> {
			System.out.println(" Thired Threads ");

		});

	
		thread2.start();
		thread3.start();
		thread.sleep(10);
		thread.sleep(10000);

	}

}
