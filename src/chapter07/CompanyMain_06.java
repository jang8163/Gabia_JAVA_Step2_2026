package chapter07;

public class CompanyMain_06 {

	public static void main(String[] args) {

		// heap
		Company company1 = new Company();
		Company company2 = new Company();

		System.out.println(company1); // chapter07.Company@2f92e0f4 -> heap 주소값
		System.out.println(company2); // chapter07.Company@28a418fc

		System.out.println("-----------------singleton----------------------");

		// static 변수는 meta space 영역, company 객체는 heap
		// Singleton: 항상 같은 Company 객체를 반환
		Company mycompany1 = Company.getInstance();
		// Company 타입의 참조 변수 mycompany1에,
		// Company 클래스의 static 메서드 getInstance()가 반환한
		// 유일한 Company 객체의 참조를 저장한다.

		Company mycompany2 = Company.getInstance();

		System.out.println(mycompany1); // @5305068a
		System.out.println(mycompany2); // @5305068a
		System.out.println(mycompany1 == mycompany2);
	}

}
