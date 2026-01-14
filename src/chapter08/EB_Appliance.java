package chapter08;

public class EB_Appliance {
	
	String brand;

	
	//오버로딩 생성자
	public EB_Appliance(String brand) {
		this.brand = brand;
	}
	
	void turnOn() {
		System.out.println(brand + " 전원을 켭니다.");
	}

	void turnOff() {
		System.out.println(brand + " 전원을 끕니다.");
	}
	
	
	

}
