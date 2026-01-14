package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DA_ComparableStudentMain_04 {

	public static void main(String[] args) {
		
		//
		List<DB_Employee> employee = new ArrayList<DB_Employee>();
		
		employee.add(new DB_Employee("Alice" , 35));
		employee.add(new DB_Employee("Bob" , 25));
		employee.add(new DB_Employee("Charlie" , 30));
		
		//Comparator 를 사용한 정렬 메서드
		Collections.sort(employee, new DC_NameComparator());
	
		System.out.println("학생들의 이름를 기준으로 오름차순 정렬");

		for(DB_Employee em : employee) {
			System.out.println(em);
		}
		
		Collections.sort(employee, new DD_AgeComparator());
		
		System.out.println("학생들의 나이를 기준으로 오름차순 정렬");

		for(DB_Employee em : employee) {
			System.out.println(em);
		}
	}

}
