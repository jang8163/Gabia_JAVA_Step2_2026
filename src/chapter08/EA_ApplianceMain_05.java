package chapter08;

public class EA_ApplianceMain_05 {

	public static void main(String[] args) {
		
		EB_Appliance tv = new EC_TV("Samsung");
		tv.turnOn();
		
		System.out.println("----------------");
		
		EB_Appliance washer = new ED_Washer("LG");
		washer.turnOn();
				
		System.out.println("----------------");
		EB_Appliance[] list = new EB_Appliance[3]; //참조공간 확보
		list[0] = new ED_Washer("LG");
		list[1] = new ED_Washer("Samsung");
		list[2] = new ED_Washer("Daewoo");
		
		for(EB_Appliance a:list) {
			a.turnOff();
		}
		
	}

}
