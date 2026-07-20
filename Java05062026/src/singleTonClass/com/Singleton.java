package singleTonClass.com;

public class Singleton {

	public static Singleton instnace;

	private Singleton() {

	}

	public static Singleton getInstance() {

		if (instnace == null) {
			instnace = new Singleton();
		}
		return instnace;

	}

	public static void main(String[] args) {

		Singleton singleton = Singleton.getInstance();

		System.out.println(singleton.toString());
	}

}
