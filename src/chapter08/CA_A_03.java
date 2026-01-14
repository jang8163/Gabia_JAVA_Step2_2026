package chapter08;

public class CA_A_03 {

	//원래는 상속 전용..? 
	//protected -> 같은 패키지에서는 public과 같음
	//같은 package 까지는 public으로 쓰임
	//다른 package에서는 private처럼 제한이 있음(상속 받으면 사용 가능)
	protected String field;
	
	//생성자

	
	protected void method() {
		System.out.println("A Class");
		System.out.println(field);
	}
}
