package Singleton.com;

public class Singletons {

	private static Singletons singletons = new Singletons();

	private Singletons() {

	}

	public static Singletons singletonss() {
		return singletons;
	}

	public static void main(String[] args) {

		Singletons obj1 = Singletons.singletonss();
		Singletons obj2 = Singletons.singletonss();

		System.out.println(obj1 == obj2); // true

	}
}
