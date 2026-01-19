package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;

public class FD_MemberHashMap2 {

	private HashMap<Integer, FB_Member> hashMap;

	
	// 생성자(HashMap 참조 메모리 확보)
	public FD_MemberHashMap2() {
		hashMap = new HashMap<Integer, FB_Member>();
    }
	
	
	// addMember
	public void addMember(FB_Member member) {
        hashMap.put(member.memberId(), member);
        
    }
	

	// removeMember: hashMap.containskey(memberId)
	public boolean removeMember(int memberId) {
        while(hashMap.containsKey(memberId)) {
            hashMap.remove(memberId);
            return true;
        
        }//w
        System.out.println(memberId + "가 존재하지 않습니다.");
        return false;
    }

	// showAllMember
	public void showAllMember() {
        Iterator<FB_Member> ir =hashMap.values().iterator();
     
        while(ir.hasNext()) {
        	FB_Member member = ir.next();
        	System.out.println(member);
        }
        System.out.println();
	}
	
//	public void showAllMember() {
//		 for (FB_Member m : hashMap.values()) {
//		        System.out.println(m);
//		    }	
//		 }
//	
  }

/*
 public class MemberHashMap {
	
	private HashMap<Integer, String> hashMap;
	
	public MemberHashMap() {
		hashMap = new HashMap<Integer, String>();
	}

	public void addMember(Member member) {
		if(!hashMap.containsKey(member.memberId())){
			hashMap.put(member.memberId(), member.memberName());
			System.out.println("멤버추가 성공!");
		}
		else {
			System.out.println("해당키는 이미 존재합니다");
		}
	}
	
	public void showAllMember() {
		for(Map.Entry<Integer, String> map : hashMap.entrySet()) {
			System.out.println("Id: " + map.getKey() + " | name: " + map.getValue());
		}
	}
	
	public void removeMember(int id) {
		if(hashMap.containsKey(id)) {
			hashMap.remove(id);
			System.out.println("멤버삭제!");
		}
		else {
			System.out.println("존재하지 않는멤버입니다");
		}
	}
}




public class MemberHashMap {

	private HashMap<Integer, Member> hashMap = new HashMap<Integer, Member>();

	// 생성자(HashMap 참조 메모리 확보)

	// addMember 메서드
	public void addMember(Member mem) {
		hashMap.put(mem.memberId(), mem);
	}

	// removeMember: hashMap.containsKey(memberId)
	public void removeMember(int num) {
		if (hashMap.containsKey(num)) {
			hashMap.remove(num);
			System.out.println(num + "번 아이디 삭제 완료");
		} else {
			System.out.println("없는 아이디");
		}
	} //removeMember
	
	public void showAllMember() {
		 for (Member m : hashMap.values()) {
		        System.out.println(m);
		    }	
		 }
		 
		 

private HashMap<Integer, String> hashMap;

  MemberHashMap() { hashMap = new HashMap<Integer, String>(); }

  void addMember(Member member) { hashMap.put(member.memberId(), member.memberName()); }

  void removeMember(int memberId) {
    if (hashMap.containsKey(memberId)) {
      String memberName = hashMap.remove(memberId);
      System.out.println(memberId + " : " + memberName + " 학생의 정보가 삭제되었습니다.\n");
    }
  }

  void showAllMember() {
    System.out.println("====== 학생 정보 ======");

    for (Integer memberId : hashMap.keySet()) System.out.println(memberId + " : " + hashMap.get(memberId));
  }

  @Override
  public int compare(Member o1, Member o2) { return Integer.compare(o1.memberId(), o2.memberId()); }
  
  
  
  
  
  
  
  
  
  private HashMap<Integer, String> hashMap;
	
	public MemberHashMap() {
		hashMap = new HashMap<Integer, String>();
	}

	public void addMember(Member member) {
		hashMap.put(member.memberId(), member.memberName());
	}
	
	public void removeMember(int key) {
		if (hashMap.containsKey(key)) {
			hashMap.remove(key);
			System.out.println(key + " - 해당하는 아이디가 삭제되었습니다.");
		} else {
			System.out.println("해당하는 아이디가 없습니다."); 
		}
		
	}
	
	public void showAllMember() {
		for (Integer hashmap:hashMap.keySet()) {
			System.out.println(hashmap + " : " + hashMap.get(hashmap));
		}
	}
 */

