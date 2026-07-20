package com.OOPSUDEMEY;

public class Demo {

	void start() {
		System.out.println("Start car");
	}

	void stop() {
		System.out.println("Stop the car");
	}

	void accelerate() {
		System.out.println("accelerating car");
	}

	public static void main(String[] args) {

		Demo demo = new Demo();
		demo.start();
		demo.accelerate();
		demo.stop();
	}
}
