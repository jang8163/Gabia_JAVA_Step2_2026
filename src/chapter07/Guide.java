package chapter07;

import java.util.Scanner;

public class Guide {
	
	//멤버변수
	static String point;
	Guest[] guest;  // String[] str = new String[5];
	Scanner scan;
	
	
	//생성자 -> 안쓰면 지우기 / 혹시나 유지보수를 위해 열어두면 좋긴함
	public Guide() {
	
	}

	public Guide(int n) {
		//목적지
		point ="발리";
		//관광객 수 만큼 메모리 참조공간 확보
		guest = new Guest[n]; //null 아직 객체가 들어갈 수 없는 상태
		//String str; -> 공간만 확보한 상태 null  /  String str=" " 공백을 넣은상태
		
		//초기화 - null 대신 객체 선언
		for(int i=0; i<n; i++) {
			guest[i] = new Guest();
		}
				
	}//Guide

	public static String getPoint() {
		return point;
	}

	
	

}
