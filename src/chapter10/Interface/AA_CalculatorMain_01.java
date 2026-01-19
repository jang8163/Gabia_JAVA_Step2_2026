package chapter10.Interface;

public class AA_CalculatorMain_01 {

	public static void main(String[] args) {

		int num1 =10;
		int num2 = 5;
		
		AB_Calc calc = new AD_CompleteCalc2();
		
		
		System.out.println("-----default Method-----");
		calc.description();
		System.out.println();
		
		System.out.println("----static Method----");
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("1~5까지의 합: " + AB_Calc.total(arr)); // 정적 메서드 호출
		System.out.println();
		
		System.out.println("----interface Method----");
		System.out.println("num1 + num2: " + calc.add(num1, num2));
		System.out.println("num1 - num2: " + calc.substaract(num1, num2));
		System.out.println("num1 X num2: " + calc.time(num1, num2));
		System.out.println("num1 / num2: " + calc.divide(num1, num2));
		System.out.println();
		
		AD_CompleteCalc2 calc2 = new AD_CompleteCalc2();
		calc2.showInfo();
		
	}

}
