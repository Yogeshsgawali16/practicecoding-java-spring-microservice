package IQVIA;

public class hashcodeEquals {

	public static void main(String[] args) {
		String s = "Nish";
		String s1 = "Nish";

		System.out.println(s1.equals(s));

		System.out.println(s1.hashCode() + s.hashCode());
		boolean s3 = s.hashCode() == s1.hashCode();

		String s2 = "Nish";
		String s4 = "Nish";

		System.out.println(s4.hashCode() == s2.hashCode());
	}

}
