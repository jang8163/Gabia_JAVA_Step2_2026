package chapter14.linkedList;

import java.util.LinkedList;
import java.util.List;

public class LinkedList_02 {

	public static void main(String[] args) {


		LinkedList<String> myList = new LinkedList<String>();
		
		myList.add("A");
		myList.add("B");
		myList.add("C");

		System.out.println(myList);
		myList.add(1,"D");              //LinkedList 삽입
		System.out.println(myList);
		
		myList.addFirst("S"); //맨앞에 넣기
		System.out.println(myList);
		System.out.println(myList.remove()); //아무것도 안넣으면 맨앞에거 삭제
		System.out.println(myList);

	}

}
