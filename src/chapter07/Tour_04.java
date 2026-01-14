package chapter07;

import java.util.Scanner;

public class Tour_04 { // Guest, Guide

	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);
		System.out.print("관광객 수: ");
		int n = scan.nextInt(); //ex) 5
		
		//초기화를 통해서 참조 메모리 확보(정확하게는 Guide의 객체의 객수)
		//guide.guest[0] ~ guide.guest[4]
		Guide guide =new Guide(n);
		
		System.out.println();
		System.out.println("관광객 등록");
		
		//이름 성별
		for(int i=0; i<n; i++) {
			System.out.print((i+1)+". 이름: ");
			String name = scan.next();
			guide.guest[i].setName(name);
			
			System.out.print((i+1)+ ". 성별: ");
			String gender = scan.next();
			guide.guest[i].setGender(gender);
			
		}//for

		System.out.println();
		//while
		outer: while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");
			
			int select = scan.nextInt();
			
			
			if(select ==1) {
				for(int i=0; i<n; i++) {
					String name = guide.guest[i].getName();
					System.out.println((i+1)+". 이름: "+ name);
					String gender = guide.guest[i].getGender();
					System.out.println((i+1)+". 성별: " + gender);
					System.out.println((i+1)+". 목적지: " + Guide.getPoint());
					System.out.println("--------------------");
				
				}//for
				
			}else if(select ==2) {
				System.out.println("현재 목적지: " + guide.point);
				System.out.print("변경할 목적지 입력: ");
				String a = scan.next(); 
				guide.point = a;
				System.out.println("목적지가 " + guide.point + "로 변경되었습니다.");
				System.out.println("--------------------");
				System.out.println("--------------------");
				
			}else if(select ==3) {
				System.out.println("종료합니다.");
				break outer;
			}else {
				System.out.println("숫자를 다시 입력하세요");
			}
		}//while
		
		
		
	
	}

}
