package Shri;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		List<Students> student = new ArrayList<Students>();

		student.add(new Students("Amit", Arrays.asList("Red", "Blue")));
		student.add(new Students("Ravi", Arrays.asList("Green", "Red")));
		student.add(new Students("Sneha", Arrays.asList("Yellow")));

		String searchcolor = "Red";

		for (Students s : student) {
			if (s.color.contains(searchcolor)) {
				System.out.println(s.name + " Like " + searchcolor);
			}
		}

	}
}
