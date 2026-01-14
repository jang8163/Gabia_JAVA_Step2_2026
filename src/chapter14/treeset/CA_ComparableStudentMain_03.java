package chapter14.treeset;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CA_ComparableStudentMain_03 {

	public static void main(String[] args) {

		//Comparable(순차정렬)
		// Alice가 this 나머지가 other
		// 끝나면 Bob이 this가 됨
		//그렇게 Charlie가 this가 되면 other charlie니까 종료

		//students
		List<CB_Student> students = new ArrayList<CB_Student>();

		students.add(new CB_Student("Alice", 85));
		students.add(new CB_Student("Bob", 85));
		students.add(new CB_Student("Charlie", 80));
		
		//Comparable을 사용한 정렬메서드
		Collections.sort(students);
		
		
		System.out.println("학생들의 점수를 기준으로 오름차순 정렬");
		for(CB_Student student : students) {
			System.out.println(student);
		}
	}

}
