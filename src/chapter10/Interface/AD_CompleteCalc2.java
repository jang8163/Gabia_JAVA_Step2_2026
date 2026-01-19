package chapter10.Interface;

public class AD_CompleteCalc2 extends AC_CompleteCalc1{

	@Override
	public int time(int num1, int num2) {
		return num1 * num2;
 	}

	@Override
	public int divide(int num1, int num2) {
		
		if(num2 !=0) {
			return num1/num2;
		}else {
		   return AB_Calc.ERROR; 
		}
	}
	//인터페이스에서 제공하는 멤버변수는 static임. 
	//클래스와 인터페이스 차이?

	@Override
	public void description() {
		super.description();
		System.out.println("공학용 계산기 추가합니다.");
	}
	
	public void showInfo() {
		System.out.println("Calc 인터페이스를 구현하였습니다");
	}
	

}
