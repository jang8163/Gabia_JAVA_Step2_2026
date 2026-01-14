package chapter09;
//단 하나라도 추상메서드가 존재하면 추상 클래스이다(키워드 :abstract )
public abstract class AD_Computer { //<- 클래스도 abstract 추가
	
	//추상 메서드 -> Body 가 없다
	//abstract 키워드 ->  추상메서드
	//추상 메서드는 상속도 못받음.
	public abstract void display(); //하위 클래스 구현부에서 구현하여 사용하라는 의미
	
	public abstract void typing();
	
	
	//일반 메서드
	public void trunOn() {
		System.out.println("전원을 켭니다.");
	}
	
	public void trunOff() {
		System.out.println("전원을 끕니다.");
	}

}
