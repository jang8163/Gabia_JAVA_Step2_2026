package chapter08;

public class EC_TV extends EB_Appliance{
	
	public EC_TV(String brand) {
		super(brand);
	}

	@Override //?재활용..?
	void turnOn() {
		//super는
		//System.out.println(brand + " 전원을 켭니다.");
		//이거 가지고 옴
		super.turnOn(); //부모 동작 유지
		System.out.println("TV 화면을 켭니다.");
	
	}

	
}
