package chapter09;

public class DA_PhoneMain_04 {

	public static void main(String[] args) {
		
		//Phone은 추상 클래스이므로 객체생성 불가
		//Phone p = new Phone();
		
		DC_SmartPhone smartPhone = new DC_SmartPhone("김자바");
		
		System.out.println(smartPhone.owner + "님");
		smartPhone.turnOn();
		smartPhone.interseatch();
		smartPhone.turnOff();

	}

}
