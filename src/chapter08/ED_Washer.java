package chapter08;

public class ED_Washer extends EB_Appliance{
	
	public ED_Washer (String brand) {
		super(brand);
	}

	@Override //덮어쓰기
	void turnOn() {
		super.turnOn();
		System.out.println("세탁기 전원을 켭니다.");
	}
	

}
