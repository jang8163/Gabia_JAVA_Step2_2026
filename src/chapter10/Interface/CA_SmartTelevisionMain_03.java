package chapter10.Interface;

public class CA_SmartTelevisionMain_03 {
	
	public static void main(String[] args) {
	
		CB_SmartTelevision tv = new CB_SmartTelevision();
		
		tv.turnOn();
		tv.setVolume(10);
		tv.turnOff();
		tv.search("www.naver.com");
		System.out.println();
		
		//Remote rc = new SmartTelevision();
		CD_Remote rc =tv;
		rc.turnOn();
		rc.setVolume(-7);
		rc.turnOff();
		System.out.println();
		
		//seachable 클래스에 정의 되어 있는 메서드만 오버라이딩된 메소드 
		//sc.turnOn();
		//sc.setVolume(-7);
		//sc.turnOff();
		CC_Searchable sc =tv;
		sc.search("www.daum.net");
		
	}

}
