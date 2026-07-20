package solidPrinciples.LTM;

public class Equlasandhashcode {

	public static void main(String[] args) {

		String s = "Yogesh";
		String s1 = "Nisha";
		String s2 = "Yogesh";

		System.out.println(s1.equals(s2));// return true or false , compare with two object
		System.out.println(s2.equals(s));

		System.out.println(s1.hashCode());// return integer value its used hashset, hashtable, hashmap
	}

}
