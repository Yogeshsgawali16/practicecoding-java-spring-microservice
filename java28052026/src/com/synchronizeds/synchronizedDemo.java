package com.synchronizeds;

class SynchronizedDemo {

	// synchronized method: only one thread allowed at a time
	synchronized void bathroom(String name) {
		System.out.println(name + " entered bathroom");

		try {
			Thread.sleep(2000); // simulate usage time
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println(name + " leaving bathroom");
	}

	// Static inner class
	static class Person extends Thread {
		SynchronizedDemo obj;
		String name;

		Person(SynchronizedDemo obj, String name) {
			this.obj = obj;
			this.name = name;
		}

		public void run() {
			obj.bathroom(name);
		}
	}

	public static void main(String[] args) {

		SynchronizedDemo sharedBathroom = new SynchronizedDemo();

		Person p1 = new Person(sharedBathroom, "Rahul");
		Person p2 = new Person(sharedBathroom, "Amit");
		Person p3 = new Person(sharedBathroom, "Neha");

		p1.start();
		p2.start();
		p3.start();
	}
}
