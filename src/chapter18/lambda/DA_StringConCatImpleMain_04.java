package chapter18.lambda;

public class DA_StringConCatImpleMain_04 {

	public static void main(String[] args) {


		String s1 = "Hello";
		String s2 = "World";
		
		//인스턴스 변수 => 객체
		System.out.println("---인스턴스 변수 => 객체--");
		DB_StringConCatImple concat1 = new DB_StringConCatImple();
		concat1.makeString(s1, s2);

		System.out.println();
		//람다식
		System.out.println("---람다식(익명의 메서드) 구현---");
		DC_StringConcat concat2 = (x, y) -> System.out.println(x + ", " + y); 
		concat2.makeString(s1, s2);
		
		System.out.println();
		//익명의 내부 클래스 방식
		System.out.println("---익명의 내부 클래스 구현---");
		//Imple 구현부
		DC_StringConcat concat3 = new DC_StringConcat() {
			
			@Override
			public void makeString(String s1, String s2) {
				System.out.println(s1 + ", " + s2);
				
			}
		};//
		
		concat3.makeString(s1, s2);
	}

}
