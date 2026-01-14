package chapter08;

public class HA_SportCar_08 extends HB_Car{

	@Override
	public void speedUp() {
		speed +=10;
		System.out.println("speed: " + speed);
	}
	
	
	
	public static void main(String[] args) {

		HA_SportCar_08 ac = new HA_SportCar_08();
		ac.speedUp();
		ac.stop(); //부모클래스 메서드
	}


}
