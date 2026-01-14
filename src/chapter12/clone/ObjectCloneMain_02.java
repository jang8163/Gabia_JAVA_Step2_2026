package chapter12.clone;

public class ObjectCloneMain_02 {

	public static void main(String[] args) throws CloneNotSupportedException {
		
	 Circle circle = new Circle(10, 20, 30);
	 Circle circlecopy = (Circle)circle.clone();
	 
	 //객체뒤에 toString이 생략되어있다? 
	 //toString이란? 인스턴스 값을 가지고 온다. 정보값
	 System.out.println(circle); 
	 System.out.println(circlecopy);

	 //toString package부터의 경로값이 나온다
	 
	 //주소값 비교 hash -ID..?  단순 상수의 주소
	 System.out.println(System.identityHashCode(circle));
	 System.out.println(System.identityHashCode(circlecopy));
	
	}

}
