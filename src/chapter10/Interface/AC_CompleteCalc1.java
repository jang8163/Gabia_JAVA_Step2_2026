package chapter10.Interface;

public abstract class AC_CompleteCalc1 implements AB_Calc{  //implements -> interface 가지고 오기

	@Override
	public int add(int num1, int num2) {
		return num1  + num2;
	}

	@Override
	public int substaract(int num1, int num2) {
		return num1 -num2;
	}

}
