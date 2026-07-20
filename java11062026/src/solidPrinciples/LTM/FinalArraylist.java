package solidPrinciples.LTM;

import java.util.ArrayList;
import java.util.List;

public class FinalArraylist {
	public static void main(String[] args) {

		final List<String> l2 = new ArrayList<String>();

		l2.add("yOGESH");// l2 = reference variables new ArrayList<String>() → object
							// final → applied to reference (l2)
		l2.add("Nish");
		l2.add("Viyu");

		// l2 = new ArrayList<String>();
		System.out.println(l2);
	}

}
