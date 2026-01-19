package chapter16;

import java.util.Scanner;

public class DA_ThrowsMain_04 {

	// 문자열 숫자로 바뀌어서 구구단 출력

	public void gugudan(String str) {
		int num = Integer.parseInt(str); // 언박싱
		for (int i = 1; i < 10; i++) {
			System.out.printf("%d * %d = %d\n", num, i, num * i);
		}
	}//

	
	// 입력한 값에서 첫번째 자리만 잘라내기
	public void getNumber(String str) throws Exception { //문제가 생기면 exception으로 넘겨
		String s = str.substring(0, 1);
		gugudan(s);
	}//
	

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		DA_ThrowsMain_04 te = new DA_ThrowsMain_04();
		
		System.out.print("구구단 숫자 입력 > ");
		String s = scanner.next();

		//te.gugudan(s);
		System.out.println();
		
		try {
			te.getNumber(s);
		} catch (Exception e) {
			e.printStackTrace(); //해당 에러문구 출력
			System.out.println("숫자를 입력하세요");
		}
		
		System.out.println("Program end!!");
		
	}

}
