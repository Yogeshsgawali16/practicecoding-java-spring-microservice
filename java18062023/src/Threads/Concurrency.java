package Threads;

public class Concurrency {

	public static void main(String[] args) {

		Thread t1 = new Thread(() -> {
			for (int i = 1; i <= 3; i++) {
				System.out.println(" Thread 1  " + i);

				try {

					Thread.sleep(1000);

				} catch (Exception e) {
					// TODO: handle exception
				}
			}

		});

		Thread t2 = new Thread(() -> {

			for (int j = 0; j <= 3; j++) {
				System.out.println(" Thread 2 " + j);
				try {
					Thread.sleep(10);
				} catch (Exception e) {
					// TODO: handle exception
				}
			}
		});
		t1.start();
		t2.start();
	}
}
