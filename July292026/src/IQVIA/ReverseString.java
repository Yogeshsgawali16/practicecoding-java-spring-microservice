package IQVIA;

public class ReverseString {

	public static void main(String[] args) {
		String s = "Nisha";

		StringBuilder builder = new StringBuilder(s).reverse();
		System.out.println(builder);
	}
}
