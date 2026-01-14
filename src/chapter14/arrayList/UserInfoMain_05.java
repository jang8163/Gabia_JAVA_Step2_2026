package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.text.html.HTMLDocument.Iterator;

public class UserInfoMain_05 {

	public static void main(String[] args) {
		//UserInfo타입의 ArrayList -> arr
		ArrayList<UserInfo> arr = new ArrayList<UserInfo>();
		
		UserInfo us;
		us = new UserInfo();
		
		while(true) {
			
			Scanner scan = new Scanner(System.in);
			System.out.print("아이디 생성(exit입력시 종료): ");
			String id = scan.next();
			
			
			if(id.equals("exit")) {
				System.out.println("프로그램 종료");
				break;
			}
			us.setId(id);	
			System.out.print("패스워드 입력: ");
			int pwd = scan.nextInt();
			us.setPwd(pwd);
			
			arr.add(us);
			for(UserInfo s : arr) {
				System.out.println(us.getId());
				System.out.println(us.getPwd());
				System.out.println("--------------------------");
			}
			
			//Iterator<UserInfo> it = arr.iterator();
//			System.out.println(us.getId());
//			System.out.println(us.getPwd());
//			System.out.println();
//			System.out.println("--------------------------");
			
		}

	}

}
