package wait.com;

//wait example
class Shared {

	synchronized void method() throws InterruptedException {
		System.out.println("Waiting ...");
		wait();
		System.out.println("Resumed");
	}

}

class Test {

	public static void main(String[] args) {

		Shared shared = new Shared();
		new Thread(() -> {
			try {
				shared.method();
			} catch (Exception e) {
				// TODO: handle exception

				System.out.println(e.getMessage());
			}
		}).start();

		new Thread(() -> {
			synchronized (shared) {
				System.out.println(" Notifying");
				shared.notify();
			}
		}).start();

	}

}
