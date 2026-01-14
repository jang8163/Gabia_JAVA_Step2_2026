package chapter15.treemap;

public class CB_Employee {
	
	String name;
	int age;

	public CB_Employee(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return name + ": " + age;
	}

}
