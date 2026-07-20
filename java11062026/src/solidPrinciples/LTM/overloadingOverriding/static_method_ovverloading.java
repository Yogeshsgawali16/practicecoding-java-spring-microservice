package solidPrinciples.LTM.overloadingOverriding;

public class static_method_ovverloading {

	static int show(int a, int b) {
		return a + b;
	}

	static int show(int a, int b, int c) {
		return a + b + c;

	}

	public static void main(String[] args) {

		// static_method_ovverloading method_ovverrding = new
		// static_method_ovverloading();
		// System.out.println(method_ovverrding.show(11, 110));

		System.out.println(static_method_ovverloading.show(111, 1110));

	}

}
