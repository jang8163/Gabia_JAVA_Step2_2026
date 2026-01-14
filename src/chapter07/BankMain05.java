package chapter07;

import java.util.Scanner;

public class BankMain05 {

	public static void main(String[] args) {
		//일산점 031-123-5678      이자율 5.3f
		//종로점 02-852-9856
		Scanner scan = new Scanner(System.in);
		System.out.print("지점명 : ");
		String point = scan.next();
		System.out.print("전화번호 : ");
		String tel = scan.next();
		
		Bank bank = new Bank(point, tel);
		
		//이자율 5.3f
		System.out.println(point + "지점의 퇴직연금의 이자를 입력하세요: ");
		//bank.interest = scan.nextFloat(); 이것도 맞긴 맞지만 static이라 옳지 않음..?
		Bank.interest = scan.nextFloat(); //이건 static이다
		bank.getBank();
		
		System.out.println();
		System.out.print("지점명 : ");
		String point2 = scan.next();
		System.out.print("전화번호 : ");
		String tel2 = scan.next();
		Bank bank2 = new Bank(point2, tel2);
		//이자율 5.3f
		System.out.println(point2 + "지점의 퇴직연금의 이자를 입력하세요: ");
		Bank.interest = scan.nextFloat(); //이건 static이다
		bank2.getBank();

	}

}
