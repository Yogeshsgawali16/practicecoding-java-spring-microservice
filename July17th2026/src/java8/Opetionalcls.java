package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Opetionalcls {

	public static void main(String[] args) {
		List<String> l1 = Arrays.asList("Arun", "Aksh", "Pramod", "Pavan", "Pg");

		Optional<String> name = l1.stream().filter(s -> s.contains("P")).findFirst();
		System.out.println(name.orElse("Not found"));

//		System.out.println(name.isEmpty());
//		System.out.println(name.isPresent());
//		System.out.println(name.orElse("Yogesh"));
//		System.out.println(name.orElseThrow());

	}
}
