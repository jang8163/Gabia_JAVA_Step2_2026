package chapter12.wrapper;

public class IntegerMain_01 {

	public static void main(String[] args) {
		
		//int : 기본형 | Integer : 참조형
		Integer i = new Integer(100); //int i =100; 
		
		Integer num = 100; //참조형 변수(오토박싱),int -> Interger //업캐스팅
		
		int iNum =  num.intValue(); //객체일때는 언박싱: 클래스(참조형) -> 일반형 //그냥 기본형일때 다운캐스팅
		
		int jNum = 200;  
		
		//언방식(Integer -> int)  -> 다운캐스팅
		int sum = iNum + jNum;
		System.out.println(sum);

		int total = num.intValue()+jNum;
		System.out.println(total);
		
		//오토박싱(int -> Integer) -> 업캐스팅
		Integer x = jNum;
		Integer y = Integer.valueOf(jNum);
		System.out.println(x);
		System.out.println(y);
		
		
	
		
		//오브젝트 ->객체인지 확인용..?  객체 by 객체 니까 Integer 을 이용해야함
		//toString을 안하면 주소 반환
		//toString 해주면  값을 반환
		//hash

	}

}
