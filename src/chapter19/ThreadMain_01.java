package chapter19;

public class ThreadMain_01 {

	public static void main(String[] args) {


		Thread_01 t = new Thread_01();
		//스레드에서는 run은 start로 부를 수도 있다.
		t.start(); //-> 동시 실행
		//t.run(); //이것도 됨/  독립적인 공간은 있지만 스레드 역할은 할 수 없다.
		for (int i = 0; i < 10; i++) System.out.println(i + "main 실행 중");
		System.out.println("main 종료");
	}

}
