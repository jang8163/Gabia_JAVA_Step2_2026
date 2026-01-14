package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PersonManager {
	
	
	public void personMgr() {
		
		int select;
		Person p;
		ArrayList<Person> personarr = new ArrayList<Person>();
		//Person 객체들만 저장할 ArrayList(personarr)
		while(true) {
			System.out.print("(1)회원가입, (2)정보삭제,(3)정보검색,(4)종료:");
		
			Scanner scan = new Scanner(System.in);
			select = scan.nextInt();

			
			switch (select) {
			case 1: {
				p = new Person();
				personarr.add(p);
				System.out.println("정보를 추가합니다.");
				System.out.print("이름 :");
				String name = scan.next();
				p.setName(name);
				
				System.out.print("나이 :");
				Integer age = (Integer)scan.nextInt();
				p.setAge(age);
				
				System.out.print("전화번호 :");
				String tel = scan.next();
				p.setTel(tel);
				System.out.println("회원가입완료");
				System.out.println();
				break;
			
			} case 2: {
				System.out.println("---정보를 삭제합니다--");
				
				Iterator<Person> it = personarr.iterator();
			
				int count =0;
				while(it.hasNext()) {
					p = it.next();
					System.out.printf("%d. " + p.getName() + " \n", count++);
				}
				
				System.out.print("탈퇴회원 이름: ");
				String name = scan.next();
				for(int i = 0; i<personarr.size();i++) {
					if(personarr.get(i).getName().equals(name)){
						personarr.remove(i);
						System.out.println(name + "님의 정보가 삭제되었습니다.");
						break;
					}else {
						if(i+1 == personarr.size()) {
							System.out.println(name + "님의 정보는 존재하지 않습니다.");
						}
					}
				}
				
				
				
//				System.out.println("삭제할 번호를 선택하세요: ");
//				personarr.<Person> remove(scan.nextInt());
//				//personarr.remove(Integer.parseInt(scan.next())-1);
//				System.out.println("해당정보를 삭제했습니다.");
//				System.out.println();
//				break;
			
			}case 3: {
				//
				
				Iterator<Person> it = personarr.iterator();
				int count =0;
				while(it.hasNext()) {
					p = it.next();
					//System.out.printf("%d." + p + " \n", count++);
					System.out.printf((count++) + ". "+ p + " ");
					// ". " 를 넣으면 결국에 string으로 바뀜.
			
					//System.out.println("이름: " + p.getName()); //이런식으로 가지고 올수도 있음
				}
				System.out.println("-----------------");
				break;
			
			}default:
				System.out.println("프로그램 종료");
				return;
			
			}
			
		}//while
		
	}
	

}
