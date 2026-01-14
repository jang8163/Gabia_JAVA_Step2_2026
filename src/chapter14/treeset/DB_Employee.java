package chapter14.treeset;


//record : 멤버변수 선언, 생성자 오보로딩, getter/setter 
public record DB_Employee(String name, int age) {//멤버변수를 넣어버림..?

	@Override
	public String toString() {
		
		return name + ": " + age;
	} 

	
	
	
}
