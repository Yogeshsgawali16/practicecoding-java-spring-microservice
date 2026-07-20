package Recoard.com;

public record Demo(String name, int age) {
	public static void main(String[] args) {

		Demo demo = new Demo("Yogesh", 29);

		System.out.println(demo.name);
		System.out.println(demo.age);
		System.out.println(demo);
	}
}
