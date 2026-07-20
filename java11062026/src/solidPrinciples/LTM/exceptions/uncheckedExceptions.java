package solidPrinciples.LTM.exceptions;

public class uncheckedExceptions {

	public static void main(String[] args) {

		try {
			int a = 10;
			System.out.println(a / 0);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Exceptions " + e.getMessage());
		}
	}

}
