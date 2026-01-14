package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList_02 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		System.out.println("list.size: " + list.size()); // 0
		
		list.add(100);
		list.add(50);
		System.out.println("list.size: " + list.size()); // 2
		
		
		for(int i=0; i<list.size();i++) {
			System.out.println(list.get(i));
		}
		
		System.out.println("-------Iterator-------");
		//list.iterator() : 일반 데이터를 반복구조로 형변환 -> hasNext()사용
		//언더플로우 - 읽을게 없는게 계속 읽음 , hasNext를 써서 멈춤..?
		//Iterator 타입
		Iterator<Integer>it = list.iterator();
		while(it.hasNext()) {
			int v = it.next(); //언박싱
			System.out.println(v);
		}
	
	}

}
