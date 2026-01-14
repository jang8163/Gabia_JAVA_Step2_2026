package chapter08;

public class HB_Car {

	public int speed;

	public void speedUp() {
		speed += 1;
	}
	
	public final void stop() { 
 		System.out.println("자동차가 멈춥니다.");
		speed =0;
	}
	
	
	
	
	
	
	
}
