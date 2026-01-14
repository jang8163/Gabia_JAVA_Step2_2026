package chapter08;

import java.util.Scanner;

public class KB_ExampleMain {
	// Example클래스를 만들고
	// getResult()함수를 정의하세요. 반환형은 정수.
	// 인자 두개(n1, n2)를 받고 -1로 리턴하게 만듭니다.

	// CalPlus클래스를 만들어 Example클래스를 상속받으세요.
	// 오버라이딩을 이용하여 Example의 getResult()함수를
	// 인자로 받은 n1과 n2를 더해주는 함수로 만듭니다.
	// 물론 리턴값도 -1이면 안되겠죠??

	// CalMinus클래스를 만들어 Example클래스를 상속받으세요.
	// 오버라이딩을 이용하여 Example의 getResult()함수를
	// 인자로 받은 n1과 n2를 빼주는 함수로 만듭니다.

	// Main에서 실행하여 아래와 같은 결과가 나오면 성공
	// CalPlus : 30
	// CalMinus : 10
	
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("정수 A를 입력하세요: ");
		int a = scan.nextInt();
		System.out.print("정수 B를 입력하세요: ");
		int b = scan.nextInt();
		
		// 방법1
		KA_Example_01[] calculators = { new KC_CalPlus(), new KD_CalMinus() };
		
		for(KA_Example_01 ca : calculators) {
			System.out.println(ca.getClass().getSimpleName()+ " : " + ca.getResult(a, b));		
		}
		
		
		/*  나의 첫 답변
		CalPlus calplus = new CalPlus();
		System.out.println("CalPlus : " + calplus.getResult(num1, num2));
		CalMinus calminus = new CalMinus();
		System.out.println("CalMinus : " + calminus.getResult(num1, num2));
		*/
		
		
		/*
	static void BA(Example01 ex) {
	System.out.println(ex.getClass().getSimpleName() + " : " + ex.getResult(20, 10));
	}
	
	static void BB(Example01[] ex) {
		for(Example01 a : ex)
			System.out.println(a.getClass().getSimpleName() + " : " + a.getResult(20, 10));
	}	
	
	public static void main(String[] args) {
		BA(new CalPlus());
		BA(new CalMinus());
		
		System.out.println();
		
		Example01[] calculators = {new CalPlus(), new CalMinus()};
		BB(calculators);
	}
	
	
	-------------------------------			
	for(Example calc : calculators) {
			System.out.println("Result: " + calc.getResult(num1, num2));
		}
		
 ---------------------------------
		
		for (Example a:calculators) {
			if (a.getResult(num1, num2)<num1) {
				System.out.println("Calculate(-) : " + a.getResult(num1, num2));
			}else {
				System.out.println("Calculate(+) : " + a.getResult(num1, num2));
			}
			
	--------------------------------------------------			
for (int i=0; i<calculators.length; i++) {
			if (i==0) {
				System.out.println("CalPlus : "+calculators[i].getResult(num1, num2));
			}
			else {
				System.out.println("CalMinus : "+calculators[i].getResult(num1, num2));
			}
		}
		
		 */
		
		//방법2 - 메서드 활용
		int plus= calc(new KC_CalPlus(),a,b);
		System.out.println("두 수의 합: " + plus);
		//int minus= calc(new CalMinus(),a,b);
		System.out.println("두 수의 차: " + calc(new KD_CalMinus(),a,b));
		
	}//main
	
	public static int calc(KA_Example_01 c1, int a, int b) {
		
		return c1.getResult(a, b);
	}
	
}
