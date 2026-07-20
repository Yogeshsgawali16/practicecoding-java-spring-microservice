package sealed.com;

public sealed class dummys permits A, B, C {

	public static void main(String[] args) {
		dummys dummys = new dummys();
		dummys.show();
	}

	public void show() {
		System.out.println("This is a sealed class ");
	}

}
