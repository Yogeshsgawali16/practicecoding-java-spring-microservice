package IQVIA.account;

import java.util.Arrays;
import java.util.List;

//capitalize the first letter 
//reverse the string once capitalize is done
//Now remove the duplicates from the string
public class dummy {

	public static void main(String[] args) {

		List<String> l1 = Arrays.asList("java", "python", "golang");

//		l1.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).forEach(System.out::println);
////
//		List<String> l2 = Arrays.asList("Java", "Python", "Golang");
//		l2.stream().map(String::trim).map(s -> new StringBuilder(s).reverse().toString()).forEach(System.out::println);
////
////		l2.stream().map(s -> s.chars().distinct().collect(StringBuilder::new, StringBuilder::appendCodePoint,
////				StringBuilder::append)).toString();

		l1.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
				.map(s -> new StringBuilder(s).reverse().toString())
				.map(s -> s.chars().distinct()
						.collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString())
				.forEach(System.out::println);

	}
}
