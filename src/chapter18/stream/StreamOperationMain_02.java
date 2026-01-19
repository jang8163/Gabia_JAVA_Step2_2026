package chapter18.stream;

import java.sql.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamOperationMain_02 {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("Sophia", "Emma", "Olivia", "Isabella", "Mia");
		Stream<String> stream = list.stream(); // Stream<String> stream = <- 이건 생략가능
		// 중간연산 sorted() 수행 후 최종연산 forEach()
		stream.sorted().forEach(System.out::println);

		// 중간연산 sorted() 수행 후 최종연산 forEach()
		// 한번 사용한 Stream은 다시사용못함.
		// 에러 : 한번 사용한 스크림은 재사용이 안됨
		// stream.filter(s -> s.contains("m")).forEach(System.out::println);
		System.out.println();
		System.out.println("m or M 이 들어간 이름 출력");
		list.stream().filter(s -> s.toUpperCase().contains("M")).forEach(System.out::println);

		System.out.println();
		System.out.println("이름 길이가 5자 이상인 이름 출력");
		list.stream().filter(s -> s.length() >= 5).forEach(System.out::println);

		// --------------------------------------------------------------
		int arr[] = { 39, 58, 88, 56, 77, 99, 23 };
		
		//오름차순 정렬 후 출력
		System.out.println("오름차순 정렬 후 출력");
		Arrays.stream(arr).sorted().forEach((i) -> System.out.println(i + " ") );
		
		System.out.println("내림차순 정렬 후 출력");

		Arrays.stream(arr)
		      .boxed() // int → Integer (Stream<Integer>)
		      .sorted((a, b) -> b - a) // 내림차순
		      .forEach(i -> System.out.println(i + " "));
		
		
		//짝수 출력(filter())
		System.out.println("짝수 출력");
		Arrays.stream(arr).filter(s -> s%2 == 0).forEach(System.out::println);
		
		//배수(filter()) &&
		System.out.println();
		System.out.println("2의 배수도 아니고, 3의 배수도 아닌 숫자 출력");
		Arrays.stream(arr).filter(s -> (s%2 != 0) && (s%3 != 0)).forEach(System.out::println);
		
	}

}
