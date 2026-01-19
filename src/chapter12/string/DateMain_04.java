package chapter12.string;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateMain_04 {

	public static void main(String[] args) {
		
		Date now = new Date();
		System.out.println(now);
		String strNow1 = now.toString();// heap에 있는 객체를 String 타입으로 변환
		System.out.println("----------------Date-------------------");
		System.out.println(strNow1);

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일 hh시 mm분 ss초"); 
		                              //내가 원하는 것만 보기 -> 년도 빼고 싶으면 안쓰면 됨.
		String strNow2 = sdf.format(now);
		System.out.println("----------------SimpleDate-------------------");
		System.out.println(strNow2);
		
		//메소드
		//그럼 오버로딩 하면 되지않나?
		//format이건 결과값만 바꾸는거
		
		//String임
		String a = String.format(strNow2, args);
		System.out.println(a);
	
	}

}
