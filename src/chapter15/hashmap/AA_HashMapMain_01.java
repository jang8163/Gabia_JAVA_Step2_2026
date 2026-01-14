package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class AA_HashMapMain_01 {
//map - 성능향상
	public static void main(String[] args) {
		  //키(주소)    객체
		Map<String, Integer> map = new HashMap<String, Integer>();
		//제네릭 타입 매개변수가 두개 
		map.put("김우진", 85); //(key(주소) , value) 쌍 -> Entry
		map.put("이수정", 90);
		map.put("박진영", 98);
		map.put("정하나", 75);
	
		System.out.println("총 Entry 수 : " + map.size());

		//객체찾기
		System.out.println("\n이수정: " + map.get("이수정"));
		System.out.println();
		
		// 키 객체 모두 받기
		Set<String> keySet = map.keySet();
		//iterator 라는 반복 순환구조로 형변환
		Iterator<String> keyIterator = keySet.iterator();
		
		while(keyIterator.hasNext()){
			String key = keyIterator.next();
			Integer value =map.get(key);
			System.out.println(key + " : " + value);
		}//while
		
		//삭제
		map.clear();
		System.out.println("총 Entry 수 : " + map.size());
		
	}

}
