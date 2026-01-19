package chapter12.string;

public class StringEqulas_03 {

	public static void main(String[] args) {

		String strVar1 = new String("홍길동"); // heap 메모리
		String strVar2 = "홍길동"; // 상수풀(JVM에서 특별관리하는 메모리 영역-> Constant pool)

		// 외부 메모리 주소 비교
		if (strVar1 == strVar2) {
			System.out.println("같은 String 객체를 참조");

		} else {
			System.out.println("다른 String 객체를 참조");
		}

		// --------------------------------------------

		// 내부 메모리 주소 비교 -> stack 메모리가 같다는 건가? 
		if (strVar1.equals(strVar2)) {
			System.out.println("같은 String 객체를 참조");

		} else {
			System.out.println("다른 String 객체를 참조");
		}
		
		String str1 = new String("test");
		String str2 = new String("test");
		
		System.out.println(str1 == str2);  //둘다 heap, 참조주소가 다름
		System.out.println(str1.equals(str2)); //data
		
		String str = "abc";
		String str3 = "abc";
		
		System.out.println(str == str3);  //상수풀
		System.out.println(str.equals(str3));
		
		Integer i1 = new Integer(100); //불필요한 객체 생성
		//그니까 상수풀에 저장해서 재사용하면 되는데 굳이 불필요하게 객체 생성했다 이런 의미
		Integer i2 = new Integer(100);
		System.out.println(i1 == i2);  //false
		System.out.println(i1.equals(i2)); //true
		
		
		
		

		
	}

}
