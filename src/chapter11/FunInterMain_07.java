package chapter11;

public class FunInterMain_07 {
//Functional Interface...?
	public void test() {
		//java 8 이후 기능 제공- 앞부분 생략 가능
		//FunInter fi = new FunInter()
		//추상 메서드 오버라이딩해서 객체 생성해줄게
		new FunInter() {
			
			@Override
			public void printData() {
				System.out.println("목요일!!");
				
			}//printData
		}.printData(); //객체명 생략시 - 객체 대신 메서드를 호출  
	}//test
	
	public static void main(String[] args) {
	
		FunInterMain_07 funinter = new FunInterMain_07();
		funinter.test();
		

	}
	


}
