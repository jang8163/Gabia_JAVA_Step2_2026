package chapter09;

public class EA_CarMain_05 {

	public static void main(String[] args) {
		
		EC_AICar aicar = new EC_AICar();
		ED_ManualCar manualcar = new ED_ManualCar();
		//방법1
		System.out.println();
		System.out.println("방법 1");
		aicar.startCar();
		aicar.drive();
		aicar.stop();
		aicar.turnOff();
		System.out.println("-----------------------");
		
		//방법2
		System.out.println();
		System.out.println("방법 2");
		a(new EC_AICar());
		System.out.println("-----------------------");
		a(new ED_ManualCar());

		//방법3
		System.out.println();
		System.out.println("방법 3");

		EB_Car mycar = new EC_AICar();
		mycar.run();
		System.out.println("-----------------------");
		EB_Car hiscar = new ED_ManualCar();
		hiscar.run();
	}
	//방법 2
	//메서드
	public static void a(EB_Car car) {
		car.run();
	}
	

}
