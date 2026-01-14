package chapter11;

//run
class Outter {
	
	//외부클래스 멤버변수
	int outNum = 100;
	static int sNum = 200;
	//밑에는 스레드에서 자동 생성해줌. 그냥 설명을 위해 잠깐 구조 보여줌.
	//Runnable은 class(x) 익명의 클래스
//	Outter out1 = new Outter();
//	System.out.println(out1);
	Runnable getRunnable(int i) {
		
		int num = 100;
		//public abstract void run(); 이게 생략 되어있는 건가? 
		//Runnable 은 추상 메서드 run 딱 하나만 들어가있음
		
		class MyRunnable implements Runnable{

			int localNum =10; // 멤버변수
			
			@Override
			public void run() {
				
				//재정의 안됨 -> Runnable 안에서는 final 처리가 되기에 재정의가 안됨
				//num =200; -> final
				//i = 100;  -> final
				System.out.println("num = " + num);
				System.out.println("localNum = " + localNum);
				System.out.println("(외부)outNum = " + outNum);

				System.out.println("(외부 Metaspace)sNum = " + Outter.sNum);
			}
			
		}//MyRunnable
		
		return new MyRunnable(); // = Runnable a = new  MyRunnable();
		
	}//getRunnable
	
}




public class LocalInner_04 {

	public static void main(String[] args) {
		Outter out = new Outter();
		Runnable runner = out.getRunnable(10);
		runner.run();
		
		
	}

}
