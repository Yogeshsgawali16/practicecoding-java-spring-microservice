package OOP.Abstraction;

abstract class Vehicle {

	abstract void start();

}

class Car extends Vehicle {

	@Override
	void start() {
		// TODO Auto-generated method stub

		System.out.println(" Car start with key");
	}

}
