package main;

public class EmplyeeDetails {

	private String name;
	private int age;

	@Override
	public String toString() {
		return "EmplyeeDetails [name=" + name + ", age=" + age + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	EmplyeeDetails(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}

}
