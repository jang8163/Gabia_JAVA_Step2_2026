package chapter14.treeset;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class Mycompare implements Comparator<String> {
	// Comparator는 @FunctionalInterface -> 추상메서드가 딱 하나임
	// Comparator 항상 비교 대상이 있어야 함. 정렬기준이 여러개..?

	@Override
	public int compare(String s1, String s2) {
		// return 0 이면 그냥 오름차순
		// * -1 하면 내림차순
		return (s1.compareToIgnoreCase(s2) * -1);
	}

}

public class BA_TreeSetMain_02 {

	public static void main(String[] args) {

		Set<String> set = new TreeSet<String>(new Mycompare());
		// 바로 객체를 넣을 수 있음 -> 그럼 FunctionalInterface 이 아니면 액박..?
		
		// Comparator는 찾아보기 bubble sorting
	

		set.add("aaa");
		set.add("zzz");
		set.add("ggg");
		set.add("kkk");
		set.add("ccc");

		System.out.println(set);
	}

}
