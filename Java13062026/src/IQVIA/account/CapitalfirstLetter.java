package IQVIA.account;

//Input : {"java", "python",golang"}

//Output:{"Java","Python"," Golang"}
import java.util.Arrays;
import java.util.List;

public class CapitalfirstLetter {

	public static void main(String[] args) {

		List<String> l1 = Arrays.asList("java", "python", "golang");

		l1.stream().map(s -> s.substring(0, 1).toUpperCase() + s.substring(1)).forEach(System.out::println);

		l1.stream().map(String::trim).map(s -> s.substring(0, 1).toUpperCase() + s.substring(1))
				.map(s -> new StringBuilder(s).reverse().toString()).forEach(System.out::println);

	}
}
