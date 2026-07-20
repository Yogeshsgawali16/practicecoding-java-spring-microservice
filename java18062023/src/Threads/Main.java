package Threads;

class Main {
	public static void main(String args[]) {

		Thread t1 = new Thread(() -> {

			System.out.println("Created a thread");

		});

		Thread t2 = new Thread(() -> {

			System.out.println("Created a 2nd thread");

		});
		Thread t3 = new Thread(() -> {

			System.out.println("Created a 3rd  thread");

		});
		Thread t4 = new Thread(() -> {

			System.out.println("Created a  4th thread");

		});
		Thread t5 = new Thread(() -> {

			System.out.println("Created a  5th thread");

		});

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();

	}

}