package chapter08;

public class IB_Employee {
	
	String name;
	int salary;
	//public Employee() {}
	public IB_Employee(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public void work() {
		System.out.println(name + " 직원이 일하고 있습니다.");
	}

	public void getInfo() {
		System.out.println("이름: " + name + " ,연봉: " + salary + "만원");
	}

}
