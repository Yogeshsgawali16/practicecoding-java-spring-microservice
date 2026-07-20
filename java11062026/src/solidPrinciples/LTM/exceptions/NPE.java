package solidPrinciples.LTM.exceptions;

public class NPE {

	public static void main(String[] args) {
		String s = null;

		System.out.println(s.length());
	}

}
