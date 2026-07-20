package solidPrinciples.LTM.overloadingOverriding;

public class OverridingDemo {

	static int show(int a, int n) {
		return a + n;
	}

	class demos extends OverridingDemo {
		static int show(int a, int n) {
			return a + n;
		}
	}

	public static void main(String[] args) {
		// OverridingDemo demo = new OverridingDemo();
		System.out.println(OverridingDemo.show(1, 1110));
	}
}
