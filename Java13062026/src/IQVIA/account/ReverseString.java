package IQVIA.account;

import java.util.Arrays;
import java.util.List;

public class ReverseString {
//output - Output:{"avaJ","nohtyP"," gnaloG"}
	public static void main(String[] args) {

		List<String> l2 = Arrays.asList("Java", "Python", " Golang");
		l2.stream().map(String::trim).map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
				.map(s -> new StringBuilder(s).reverse().toString()).forEach(System.out::println);
	}

}
