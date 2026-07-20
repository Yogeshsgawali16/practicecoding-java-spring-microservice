package solidPrinciples.OOP;

interface vehicle {
	void start();
}

public class Abstactdemo implements vehicle {
	public void start() {

		System.out.println("Car starts with key ignition");

	}

	public static void main(String[] args) {

		vehicle vehicle = new Abstactdemo();
		vehicle.start();

	}

}
