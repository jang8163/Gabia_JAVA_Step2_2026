package chapter18.stream;

import java.util.Arrays;
import java.util.List;

public class StreamMain_01 {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("je", "emily", "kevin", "Brain", "e");

		//길이가 3이상인 이름을 대문자로 바꾸고 정렬하여 출력
		names.stream().filter(name -> name.length()>=3).map(String::toUpperCase).sorted()
		.forEach(System.out::println);  //->외우기
		
		
		
//		::는 메서드 참조 (Method Reference) 다.
//		람다를 더 간결하게 표현하는 문법이고, 새 기능이 아니라 람다의 축약형이다.
//		x -> System.out.println(x)
//		System.out::println
	}

}
