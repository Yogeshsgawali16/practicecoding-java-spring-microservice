package solidPrinciples.LTM.java8;

interface ABC {
	int show(int a, int b);
}

public class lamdhaDemo {

	public static void main(String[] args) {

		ABC abc = (a, b) -> {
			System.out.println(a + b);
			return a + b;

		};

		int result = abc.show(11, 11);
		System.out.println(result);

	}

}
