package java17.com;

// use recoards 
public class Students {

	record Student(int id, String name) {

	}

	public static void main(String[] args) {

		Student student = new Student(1, "Yogesh");
		System.out.println(student.name);
	}

}
