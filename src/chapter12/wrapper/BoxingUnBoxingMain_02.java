package chapter12.wrapper;

public class BoxingUnBoxingMain_02 {

	public static void main(String[] args) {
		
		
		//객체를 바꾸는 거->박싱 언방식  //힙메모리냐 스택메모리냐
		//용량을 바꿀때(자료형을 바꿀때 ) ->업캐스팅 다운캐스팅
		
		//AutoBoxing(Integer)
		Integer obj1 = new Integer(100);
		Integer obj2 = new Integer(200);
		Integer obj3 = Integer.valueOf(300); //권장되는 방식은 아님
		Integer total1 = obj1 + obj2;
		Integer total2 = obj2 + obj3;
		
		System.out.println("Integer total1: " + total1);
		System.out.println("Integer total1: " + total2);
		
		Integer obj = 100;
		System.out.println("value: " + obj.intValue()); //언방식 처리
	
		obj1.intValue(); //언방식
		int value1 = obj1; //언방식했기에 가능
		int value2 = obj2.intValue();
		int value3 = obj3.intValue();
		
		Integer total3 =value1 + value2;
		Integer total4 =value2 + value3;
		
		System.out.println("Integer total3: " + total3);
		System.out.println("Integer total4: " + total4);
	
	}

}
