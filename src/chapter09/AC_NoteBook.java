package chapter09;

public abstract class AC_NoteBook extends AD_Computer{

	//computer는 추상메서드
	//상속받은 두개의 추상메서드 중 하나만 정의할 경우 아직도 추상 클래스로 간주
	//오버라이딩해서 메서드를 완성하든, 아니면 abstract 를 추가해서 여전히 추상클래스이다 표시
	@Override
	public void display() {
		System.out.println("NoteBook Display()");
		
	}

	

}
