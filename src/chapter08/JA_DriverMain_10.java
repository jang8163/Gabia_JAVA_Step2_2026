package chapter08;

public class JA_DriverMain_10 {

	public static void main(String[] args) {
		JB_Driver driver =new JB_Driver();
		//자바 8이전 방법
		//Vehicle vehicleBus = new Bus();
		//driver.drive(vehicleBus);
		driver.drive(new JC_Bus());
		System.out.println();
		driver.drive(new JD_Taxi());
		JD_Taxi taxi = new JD_Taxi();
		taxi.run();
	}

}
