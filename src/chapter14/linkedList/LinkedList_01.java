package chapter14.linkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedList_01 {

	public static void main(String[] args) {
		
		ArrayList<String> list1 = new ArrayList<String>();
	 
		LinkedList<String> list2 = new LinkedList<String>();
		
		long startTime1;
		long endTime1;
		
		//ArrayLIst의 작업
		startTime1 = System.nanoTime();		//나노초 계산
		
		for(int i =0; i<10000; i++) {
			list1.add(0, String.valueOf(i)); //ArrayList 
			//System.out.println(i);
		}
		
		endTime1 = System.nanoTime();

		System.out.println("ArrayList 작업시간: " + (endTime1-startTime1)+ "ns");
		
		
//--------------------------------------------------------------------------
		
		System.out.println();
		long startTime2;
		long endTime2;
		
		//LinkedLIst의 작업
		startTime2 = System.nanoTime();		//나노초 계산
		
		for(int i =0; i<10000; i++) {
			list2.add(0, String.valueOf(i)); //LinkedLIst 
			//System.out.println(i);
		}
		
		endTime2 = System.nanoTime();

		System.out.println("LinkedLIst 작업시간: " + (endTime2-startTime2)+ "ns");
		
		//linkedlist가 더 빨라야 됨
	}

}
